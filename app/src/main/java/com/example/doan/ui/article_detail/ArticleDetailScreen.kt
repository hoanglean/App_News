package com.example.doan.ui.article_detail

import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.navigation.NavController
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.example.doan.data.model.Article
import com.example.doan.theme.mediumPadding
import com.example.doan.theme.xLargePadding
import com.example.doan.ui.common.PulseAnimation // Đảm bảo PulseAnimation khả dụng
import com.example.doan.utils.shareLink
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import com.example.doan.R
import org.koin.androidx.compose.koinViewModel
import androidx.compose.ui.platform.LocalContext
import coil.request.ImageRequest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ArticleDetailScreen(
    navController: NavController,
    currentArticle: Article
) {
    val articleDetailViewModel = koinViewModel<ArticleDetailViewModel>()

    LaunchedEffect(currentArticle) {
        Log.d("ArticleDetail", "Checking bookmark status for Article: ${currentArticle.title}")
        articleDetailViewModel.isArticleBookmark(currentArticle)
    }

    val urlHandler = LocalUriHandler.current
    val context = LocalContext.current

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = {
                        navController.navigateUp()
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Default.ArrowBack,
                            contentDescription = stringResource(R.string.back)
                        )
                    }
                },
                title = {
                    Text(
                        text = stringResource(R.string.news_detail),
                        style = MaterialTheme.typography.headlineSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                },
                actions = {
                    IconButton(onClick = {
                        // Hàm shareLink cần được triển khai
                        shareLink(context, currentArticle.url)
                    }) {
                        Icon(
                            imageVector = Icons.Filled.Share,
                            contentDescription = stringResource(R.string.share_article)
                        )
                    }
                    IconButton(onClick = {
                        urlHandler.openUri(currentArticle.url)
                    }) {
                        Icon(
                            painter = painterResource(R.drawable.ic_browse),
                            contentDescription = stringResource(R.string.open_in_browser)
                        )
                    }
                    IconButton(onClick = {
                        articleDetailViewModel.bookmarkArticle(currentArticle)
                    }) {
                        // Theo dõi trạng thái bookmark từ ViewModel
                        Icon(
                            painter = painterResource(
                                // Sử dụng .value nếu isBookmarked là State<Boolean>
                                if (articleDetailViewModel.isBookmarked) R.drawable.ic_bookmark_filled
                                else R.drawable.ic_bookmark_outlined
                            ),
                            contentDescription = stringResource(
                                if (articleDetailViewModel.isBookmarked) R.string.remove_from_bookmarks
                                else R.string.add_to_bookmarks
                            )
                        )
                    }
                },
            )
        },
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentPadding = PaddingValues(horizontal = xLargePadding, vertical = mediumPadding),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(mediumPadding)
        ) {
            // Item hiển thị ảnh chính của bài viết
            item {
                // Sử dụng Box để giữ kích thước cố định/tỷ lệ cho vùng ảnh
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(16f / 9f) // Tỷ lệ 16:9 cho ảnh lớn
                        .clip(RoundedCornerShape(10)), // Bo tròn góc
                    contentAlignment = Alignment.Center // Căn giữa nội dung bên trong Box
                ) {
                    // --- Bắt đầu Logic tải và hiển thị ảnh (Áp dụng từ ArticleItem) ---

                    // Khởi tạo ImageRequest Builder
                    val imageRequestBuilder = remember(currentArticle.urlToImage) {
                        ImageRequest.Builder(context)
                            // Sử dụng URL nếu không rỗng/null, ngược lại model sẽ là null
                            .data(currentArticle.urlToImage.takeIf { !it.isNullOrBlank() })
                            .addHeader("User-Agent", "Mozilla/5.0") // Thêm header nếu cần
                            .crossfade(true) // Hiệu ứng mờ dần
                            // Thêm các tùy chọn khác nếu cần (ví dụ: cache)
                            .build()
                    }

                    // Sử dụng rememberAsyncImagePainter với placeholder và error
                    val painter = rememberAsyncImagePainter(
                        model = imageRequestBuilder,
                        placeholder = painterResource(id = R.drawable.logo), // Ảnh chờ/fallback khi URL rỗng/null
                        error = painterResource(id = R.drawable.logo),       // Ảnh hiển thị khi tải lỗi
                        onSuccess = {
                            Log.d("ArticleDetail", "Image loaded successfully for URL: ${currentArticle.urlToImage}")
                        },
                        onError = {
                            Log.e("ArticleDetail", "Image loading failed for URL: ${currentArticle.urlToImage}: ${it.result.throwable.message}")
                            it.result.throwable.printStackTrace() // In stack trace chi tiết lỗi
                        }
                    )

                    // Lấy trạng thái của painter
                    val painterState = painter.state

                    // Hiển thị hiệu ứng đang tải (PulseAnimation) chỉ khi painter đang ở trạng thái Loading hoặc Empty
                    if (painterState is AsyncImagePainter.State.Loading || painterState is AsyncImagePainter.State.Empty) {
                        PulseAnimation( // Đảm bảo PulseAnimation đã được định nghĩa
                            modifier = Modifier.fillMaxSize() // Lấp đầy Box
                        )
                    }

                    // Animation alpha khi tải thành công (để ảnh mờ dần hiện ra)
                    val alpha: Float by animateFloatAsState(
                        targetValue = if (painterState is AsyncImagePainter.State.Success) 1f else 0f,
                        animationSpec = tween(durationMillis = 800),
                        label = "imageAlphaTransitionDetail" // Nhãn cho animation
                    )

                    // Hiển thị Composable Image bất kể trạng thái, sử dụng painter
                    // graphicsLayer sẽ điều khiển hiển thị dựa trên trạng thái và animation
                    Image(
                        painter = painter, // Sử dụng painter từ rememberAsyncImagePainter
                        contentDescription = currentArticle.title,
                        contentScale = ContentScale.Crop, // Cắt ảnh để lấp đầy vùng Box
                        modifier = Modifier
                            .fillMaxSize() // Lấp đầy Box kích thước cố định
                            // Áp dụng graphicsLayer để điều khiển hiển thị (ví dụ: làm mờ dần)
                            .graphicsLayer {
                                // Áp dụng alpha từ animation (chỉ khi Success)
                                this.alpha = alpha

                                // Nếu trạng thái là Error, đảm bảo ảnh lỗi hiển thị đầy đủ (alpha=1f)
                                // (trường hợp này alpha từ animation đang là 0f)
                                if (painterState is AsyncImagePainter.State.Error) {
                                    this.alpha = 1f
                                }
                                // Khi đang tải, ẩn ảnh gốc/placeholder bằng cách đặt alpha về 0
                                // để chỉ hiển thị PulseAnimation.
                                if (painterState is AsyncImagePainter.State.Loading || painterState is AsyncImagePainter.State.Empty) {
                                    this.alpha = 0f
                                }

                                // Bỏ các animation xoay/scale phức tạp nếu không cần thiết cho ảnh chính
                                // rotationX = (1f - alpha) * 0f // Example: remove rotation
                            }
                    )
                    // --- Kết thúc Logic tải và hiển thị ảnh ---
                }
            }

            // Item hiển thị tiêu đề
            item {
                Text(
                    text = currentArticle.title,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            // Item hiển thị mô tả (nếu có)
            currentArticle.description?.let { description ->
                item {
                    Text(
                        text = description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.secondary
                    )
                }
            }

            // Item hiển thị ngày xuất bản (nếu có)
            // Thêm null check cho publishedAt
            currentArticle.publishedAt?.let { publishedAt ->
                item {
                    Text(
                        text = publishedAt,
                        style = MaterialTheme.typography.bodySmall, // Có thể dùng style nhỏ hơn
                        color = MaterialTheme.colorScheme.onSurfaceVariant // Màu phụ
                    )
                }
            }

            // Item hiển thị nội dung (nếu có)
            currentArticle.content?.let { content ->
                item {
                    Text(
                        text = content,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }
    }
}

// Giả sử PulseAnimation được định nghĩa trong package com.example.doan.ui.common
// Giả sử shareLink(context, url) là một hàm global function hoặc extension function
// Giả sử articleDetailViewModel.isBookmarked là một State<Boolean> hoặc có backing field
// Giả sử articleDetailViewModel.bookmarkArticle(currentArticle) cập nhật trạng thái isBookmarked
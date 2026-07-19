package com.example.doan.ui.common

import android.util.Log
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import coil.compose.AsyncImagePainter
import coil.compose.rememberAsyncImagePainter
import com.example.doan.data.model.Article
import com.example.doan.theme.imageSize // Giả sử các biến này đã được định nghĩa
import com.example.doan.theme.xSmallPadding
import com.example.doan.theme.xxSmallPadding
import com.example.doan.R // Giả sử R.drawable.logo tồn tại

@Composable
fun ArticleItem(
    article: Article,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(10),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(xSmallPadding),
            // Thêm padding cho nội dung của Row để tạo khoảng trống tốt hơn bên trong card
            modifier = Modifier.padding(xSmallPadding)
        ) {
            // Tạo AsyncImagePainter
            val painter = rememberAsyncImagePainter(
                model = article.urlToImage.takeIf { !it.isNullOrBlank() } ?: R.drawable.logo, // Sử dụng logo dự phòng nếu URL rỗng
                // Tùy chọn: Thêm placeholder hoặc error painter nếu bạn cần logic dự phòng cụ thể hơn
                // placeholder = painterResource(id = R.drawable.placeholder_image),
                // error = painterResource(id = R.drawable.error_image),
                onSuccess = {
                    // Log hoặc thực hiện hành động khi tải thành công nếu cần
                    Log.d("ArticleItem", "Ảnh tải thành công cho ${article.title}")
                },
                onError = {
                    // Log hoặc thực hiện hành động khi tải lỗi nếu cần
                    Log.e("ArticleItem", "Tải ảnh lỗi cho ${article.title}: ${it.result.throwable.message}")
                    // Fallback trong model đã xử lý việc hiển thị R.drawable.logo khi lỗi
                }
            )

            val painterState = painter.state

            // Hiển thị hiệu ứng đang tải hoặc placeholder khi ảnh đang tải
            if (painterState is AsyncImagePainter.State.Loading || painterState is AsyncImagePainter.State.Empty) {
                // Bạn có thể đặt Composable PulseAnimation của mình ở đây
                PulseAnimation( // Đảm bảo PulseAnimation đã được định nghĩa và hoạt động
                    modifier = Modifier
                        .size(imageSize)
                        .clip(RoundedCornerShape(10))
                        .align(Alignment.CenterVertically) // Căn giữa theo chiều dọc nếu cần
                )
            }

            // Hiệu ứng chuyển đổi dựa trên trạng thái thành công
            // Giá trị chuyển đổi này sẽ đi từ 0f đến 1f khi ảnh tải thành công
            val transition by animateFloatAsState(
                targetValue = if (painterState is AsyncImagePainter.State.Success) 1f else 0f,
                animationSpec = tween(durationMillis = 800),
                label = "imageLoadTransition" // Thêm nhãn để dễ gỡ lỗi
            )

            // Hiển thị Composable Image bất kể trạng thái tải là gì
            // Nó sẽ tự động sử dụng painter đúng dựa trên trạng thái (đang tải, thành công, lỗi)
            Image(
                painter = painter, // Sử dụng painter từ rememberAsyncImagePainter
                contentDescription = article.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(imageSize) // Áp dụng kích thước ở đây
                    .clip(RoundedCornerShape(10)) // Áp dụng cắt bo tròn ở đây
                    // Áp dụng graphicsLayer dựa trên giá trị chuyển đổi animation
                    .graphicsLayer {
                        // Chỉ áp dụng biến đổi nếu animation đã bắt đầu (tức là ảnh đã tải)
                        if (transition > 0f || painterState is AsyncImagePainter.State.Error) {
                            // Áp dụng hiệu ứng chỉ khi thành công
                            if (painterState is AsyncImagePainter.State.Success) {
                                rotationX = (1f - transition) * 30f // Xoay từ 30deg đến 0deg
                                val scale = 0.8f + (0.2f * transition) // Scale từ 0.8 đến 1.0
                                scaleX = scale
                                scaleY = scale
                                alpha = transition // Fade in từ 0 đến 1
                            } else if (painterState is AsyncImagePainter.State.Error && transition == 0f) {
                                // Có thể thêm hiệu ứng khác cho trạng thái lỗi nếu cần, ví dụ: alpha = 1f
                                alpha = 1f // Đảm bảo ảnh lỗi hiển thị
                            }
                        } else if (painterState is AsyncImagePainter.State.Empty || painterState is AsyncImagePainter.State.Loading) {
                            // Khi đang tải, có thể thiết lập graphicsLayer mặc định hoặc ẩn ảnh gốc
                            alpha = 0f // Ẩn ảnh gốc khi đang hiển thị PulseAnimation
                        }
                    }
                    .align(Alignment.CenterVertically) // Căn chỉnh ảnh theo chiều dọc trong row
            )


            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(vertical = xxSmallPadding), // Thêm khoảng đệm dọc cho cột text
                verticalArrangement = Arrangement.spacedBy(xxSmallPadding)
            ) {
                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    overflow = TextOverflow.Ellipsis,
                    maxLines = 2
                )

                article.description?.let {
                    Text(
                        text = it,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 2
                    )
                }

                Text(
                    text = article.source.name,
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

// Giả sử PulseAnimation được định nghĩa ở nơi khác hoặc thay thế bằng Box đơn giản có nền

package com.hypaintbrush.app.helper

import android.content.Context
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Build
import android.widget.ImageView
import androidx.appcompat.widget.AppCompatImageView
import coil.ComponentRegistry
import coil.ImageLoader
import coil.decode.GifDecoder
import coil.decode.ImageDecoderDecoder
import coil.decode.VideoFrameDecoder
import coil.load
import coil.request.CachePolicy
import coil.request.Disposable
import coil.request.ImageRequest
import coil.request.videoFrameMillis
import coil.size.Scale
import coil.size.ViewSizeResolver
import coil.transform.CircleCropTransformation
import coil.transform.RoundedCornersTransformation
import com.hypaintbrush.app.R
import jp.wasabeef.transformers.coil.BlurTransformation


/**
 * Description: CoilHelper
 */
class CoilHelper private constructor(context: Context) {

    private val imageLoader: ImageLoader = ImageLoader.Builder(context)
        .okHttpClient(UnsafeOkHttpClient.getUnsafeOkHttpClient()) // 信任所有域名
        .memoryCachePolicy(CachePolicy.ENABLED)  // 启用内存缓存
        .diskCachePolicy(CachePolicy.ENABLED) // 启用磁盘缓存
        .crossfade(false) // 禁用淡入淡出
        .build()

    companion object {
        @Volatile
        private var instance: CoilHelper? = null

        fun init(context: Context) {
            if (instance == null) {
                synchronized(CoilHelper::class.java) {
                    if (instance == null) {
                        instance = CoilHelper(context.applicationContext)
                    }
                }
            }
        }

        fun get(): CoilHelper {
            return instance ?: throw IllegalStateException("CoilHelper is not initialized. Call init(context) first.")
        }
    }


    // 加载图片
    fun loadImage(imageView: AppCompatImageView?, url: String?) {
        imageView?.apply {
            // 重置 ImageView 状态
            scaleType = ImageView.ScaleType.FIT_XY // 或者 FIT_XY
            load(url, imageLoader) {
                scale(Scale.FILL)
                placeholder(R.drawable.ic_transparent)
                error(R.drawable.ic_default_cover)
                allowHardware(false)
                crossfade(300)
                size(ViewSizeResolver(this@apply)) // 确保尺寸正确
            }
        }
    }

    // 加载图片
    fun loadImage(imageView: AppCompatImageView?, url: String?,errorDrawable: Drawable) {
        imageView?.apply {
            // 重置 ImageView 状态
            scaleType = ImageView.ScaleType.FIT_XY // 或者 FIT_XY
            load(url, imageLoader) {
                scale(Scale.FILL)
                placeholder(R.drawable.ic_transparent)
                error(errorDrawable)
                allowHardware(false)
                crossfade(300)
                size(ViewSizeResolver(this@apply)) // 确保尺寸正确
            }
        }
    }


    //高斯模糊
    fun loadBlurredImage(context: Context,imageView: AppCompatImageView?, url: String?) {
        imageView?.load(url, imageLoader) {
            scale(Scale.FILL) // 填充模式
            placeholder(R.drawable.ic_transparent) // 占位符
            error(R.drawable.ic_default_cover) // 加载失败时显示的图片
            transformations(BlurTransformation(context, radius = 8, sampling = 1)) // 添加高斯模糊
            crossfade(300)
        }
    }



    //加载图片
    fun loadImage(imageView: AppCompatImageView?,drawable:Drawable?){
        imageView!!.load(drawable!!,imageLoader){
            scale(Scale.FILL)//填充模式
            placeholder(R.drawable.ic_transparent)//占位符
            error(R.drawable.ic_default_cover)//错误图
        }
    }

    //加载图片
    fun loadImage(imageView: AppCompatImageView?,uri:Uri?){
        imageView!!.load(uri!!,imageLoader){
            scale(Scale.FILL)//填充模式
            placeholder(R.drawable.ic_transparent)//占位符
            error(R.drawable.ic_default_cover)//错误图
        }
    }

    //加载图片
    fun loadImage(imageView: AppCompatImageView?,str:String?,error:Drawable,placeholder:Drawable){
        imageView!!.load(str!!){
            scale(Scale.FILL)//填充模式
            crossfade(true)//淡入淡出
            placeholder(placeholder)//占位符
            error(error)//错误图
            memoryCachePolicy(CachePolicy.ENABLED)  // 启用内存缓存
            diskCachePolicy(CachePolicy.ENABLED)//磁盘缓存
        }
    }

    //加载图片 可设置宽高
    fun loadImage(imageView: AppCompatImageView?,str:String?,error:Drawable,placeholder:Drawable, width: Int?,  height: Int?){
        imageView!!.load(str!!){
            scale(Scale.FILL)//填充模式
            crossfade(true)//淡入淡出
            size(width!!,height!!)//大小
            placeholder(placeholder)//占位符
            error(error)//错误图
            memoryCachePolicy(CachePolicy.ENABLED)  // 启用内存缓存
            diskCachePolicy(CachePolicy.ENABLED)//磁盘缓存
        }
    }

    //Gif
    fun loadGifImage(context: Context, imageView: AppCompatImageView?, str:String?, round: Float){
        val imageLoader = ImageLoader.Builder(context)
            .components(fun ComponentRegistry.Builder.() {
                if (Build.VERSION.SDK_INT >= 28) {//AnimatedImageDecoder
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            })
            .memoryCachePolicy(CachePolicy.ENABLED) //缓存
            .diskCachePolicy(CachePolicy.ENABLED) //缓存
            .crossfade(true)//淡入淡出
            .build()
        imageView!!.load(str!!,imageLoader){
            //圆角--指定上下左右圆角弧度
            transformations(
                RoundedCornersTransformation(
                    topLeft = round,
                    topRight = round,
                    bottomLeft = round,
                    bottomRight = round
                )
            )
            scale(Scale.FILL)//填充模式
        }
    }

    fun loadGifImage(context: Context,imageView: AppCompatImageView,str: Any,callback: OnLoadCallback): Disposable {
        val imageLoader = ImageLoader.Builder(context)
            .components {
                if (Build.VERSION.SDK_INT<28){
                    // 使用 GIF 解码器
                    add(GifDecoder.Factory())
                }else{
                    // 或者使用 ImageDecoder（API 28+）
                    add(ImageDecoderDecoder.Factory())
                }
            }
            .memoryCachePolicy(CachePolicy.ENABLED)
            .diskCachePolicy(CachePolicy.ENABLED)
            .crossfade(true)
            .build()

        val request = ImageRequest.Builder(context)
            .data(str)
            .crossfade(true) // 为加载图像添加淡入淡出效果
            .error(com.google.android.material.R.drawable.mtrl_ic_error) // 错误时的占位符
            .listener(
                onStart = {
                    // 加载开始时的回调
                    Logger.d( "Loading started")
                },
                onSuccess = { _, _ ->
                    callback.callback(true)
                    // 成功加载后的回调
                    Logger.d( "Loading succeeded")
                },
                onError = { _, throwable ->
                    callback.callback(false)
                    // 加载错误的回调
                    Logger.d(  "Loading failed"+ throwable)
                }
            )
            .target(imageView)
            .build()

        return imageLoader.enqueue(request)
    }

    //Gif
    fun loadGifImage(context: Context, imageView: AppCompatImageView?, uri:Uri?, round: Float){
        val imageLoader = ImageLoader.Builder(context)
            .components(fun ComponentRegistry.Builder.() {
                if (Build.VERSION.SDK_INT >= 28) {
                    add(ImageDecoderDecoder.Factory())
                } else {
                    add(GifDecoder.Factory())
                }
            })
            .memoryCachePolicy(CachePolicy.ENABLED) //缓存
            .diskCachePolicy(CachePolicy.ENABLED) //缓存
            .crossfade(true)//淡入淡出
            .build()
        imageView!!.load(uri!!,imageLoader){
            //圆角--指定上下左右圆角弧度
            transformations(
                RoundedCornersTransformation(
                    topLeft = round,
                    topRight = round,
                    bottomLeft = round,
                    bottomRight = round
                )
            )
            scale(Scale.FILL)//填充模式
        }
    }

    //加载圆形图片
    fun loadImageCircle(imageView: AppCompatImageView?, str:String?) {
        imageView!!.load(str!!) {
            crossfade(true)// 淡入淡出
            scale(Scale.FILL)//填充模式
            memoryCachePolicy(CachePolicy.ENABLED)  //缓存
            diskCachePolicy(CachePolicy.ENABLED)  //缓存
            placeholder(R.drawable.ic_transparent)//占位符
            error(R.drawable.ic_default_cover)//错误图
            transformations(CircleCropTransformation())//圆形
        }
    }

    //加载圆形图片
    fun loadImageCircle(imageView: AppCompatImageView?, drawable:Drawable?) {
        imageView!!.load(drawable!!) {
            crossfade(true)// 淡入淡出
            scale(Scale.FILL)//填充模式
            diskCachePolicy(CachePolicy.ENABLED)  //缓存
            memoryCachePolicy(CachePolicy.ENABLED)  //缓存
            placeholder(R.drawable.ic_transparent)//占位符
            error(R.drawable.ic_default_cover)//错误图
            transformations(CircleCropTransformation())//圆形
        }
    }

    //加载圆形图片
    fun loadImageCircle(imageView: AppCompatImageView?, str:String?,error:Drawable) {
        imageView!!.load(str!!) {
            crossfade(true)// 淡入淡出
            scale(Scale.FILL)//填充模式
            diskCachePolicy(CachePolicy.ENABLED)  //缓存
            memoryCachePolicy(CachePolicy.ENABLED)  //缓存
            placeholder(R.drawable.ic_transparent)//占位图
            error(error)//错误图
            transformations(CircleCropTransformation())//圆形
        }
    }

    //加载圆角
    fun loadImageRounded(imageView: AppCompatImageView?, str:String?, f: Float?) {
        imageView!!.load(str, imageLoader) {
            scale(Scale.FILL) // 填充模式
            placeholder(R.drawable.ic_transparent) // 占位符
            allowHardware(false)
            error(R.drawable.ic_default_cover) // 加载失败时显示的图片
            crossfade(300)
            transformations(
                RoundedCornersTransformation(//圆角--指定上下左右圆角弧度
                    topLeft = f!!,
                    topRight = f,
                    bottomLeft = f,
                    bottomRight = f
                )
            )
        }
    }
    //加载圆角
    fun loadImageRounded(imageView: AppCompatImageView?, str:String?, topLeft: Float?, topRight: Float?, bottomLeft: Float?, bottomRight: Float?) {
        imageView!!.load(str!!) {
            crossfade(true)// 淡入淡出
            scale(Scale.FILL)//填充模式
            memoryCachePolicy(CachePolicy.ENABLED) //缓存
            diskCachePolicy(CachePolicy.ENABLED) //缓存
            placeholder(R.drawable.ic_transparent)//占位符
            error(R.drawable.ic_default_cover)//错误图
            transformations(
                RoundedCornersTransformation(//圆角--指定上下左右圆角弧度
                    topLeft = topLeft!!,
                    topRight = topRight!!,
                    bottomLeft = bottomLeft!!,
                    bottomRight = bottomRight!!
                )
            )
        }
    }

    //加载圆角
    fun loadImageRounded(imageView: AppCompatImageView?, str:String?,error:Drawable,placeholder:Drawable, topLeft: Float?, topRight: Float?, bottomLeft: Float?, bottomRight: Float?) {
        imageView!!.load(str!!) {
            crossfade(true)// 淡入淡出
            scale(Scale.FILL)//填充模式
            diskCachePolicy(CachePolicy.ENABLED) //缓存
            memoryCachePolicy(CachePolicy.ENABLED) //缓存
            placeholder(placeholder)//占位图
            error(error)//错误图
            transformations(
                RoundedCornersTransformation(//圆角--指定上下左右圆角弧度
                    topLeft = topLeft!!,
                    topRight = topRight!!,
                    bottomLeft = bottomLeft!!,
                    bottomRight = bottomRight!!
                )
            )
        }
    }


    //Video
    fun loadVideoImage(context: Context, imageView: AppCompatImageView?, str:String?, round: Float){
        val imageLoader = ImageLoader.Builder(context)
            .components(fun ComponentRegistry.Builder.() {
                add(VideoFrameDecoder.Factory())
            })
            .memoryCachePolicy(CachePolicy.ENABLED) //缓存
            .crossfade(true)//淡入淡出
            .build()
        imageView!!.load(str,imageLoader){
            //圆角--指定上下左右圆角弧度
            transformations(
                RoundedCornersTransformation(
                    topLeft = round,
                    topRight = round,
                    bottomLeft = round,
                    bottomRight = round
                )
            )
            scale(Scale.FILL)//填充模式
            videoFrameMillis(1000)//从视频中提取的帧的时间码
        }
    }

    interface OnLoadCallback {
        // isSuccess   是否加载成功
        fun callback(isSuccess: Boolean)
    }

}
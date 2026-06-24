package com.cuahangkinhmat.util;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.ImageView;

import com.cuahangkinhmat.R;

import java.io.File;

public class HinhAnhUtils {

    public static void hienThi(ImageView imageView, String duongDanAnh) {
        imageView.setImageDrawable(null);

        if (duongDanAnh == null || duongDanAnh.trim().isEmpty()) {
            imageView.setImageResource(R.mipmap.ic_launcher);
            return;
        }

        try {
            if (duongDanAnh.startsWith("content://")
                    || duongDanAnh.startsWith("file://")) {
                imageView.setImageURI(Uri.parse(duongDanAnh));
                if (imageView.getDrawable() != null) {
                    return;
                }
            }

            File file = new File(duongDanAnh);
            if (file.exists()) {
                Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
                if (bitmap != null) {
                    imageView.setImageBitmap(bitmap);
                    return;
                }
            }
        } catch (Exception ignored) {
        }

        imageView.setImageResource(R.mipmap.ic_launcher);
    }
}

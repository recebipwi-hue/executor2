package com.roblox.executor;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public final class Net {

    public static File download(Context ctx, String url, String fileName) throws IOException {
        File dir = new File(ctx.getFilesDir(), "apk");
        if (!dir.exists() && !dir.mkdirs()) throw new IOException("sem pasta");
        File out = new File(dir, fileName);

        HttpURLConnection conn = (HttpURLConnection) new URL(url).openConnection();
        conn.setConnectTimeout(20000);
        conn.setReadTimeout(60000);
        conn.setInstanceFollowRedirects(true);
        conn.connect();

        int code = conn.getResponseCode();
        if (code < 200 || code >= 300) throw new IOException("HTTP " + code);

        InputStream in = conn.getInputStream();
        FileOutputStream fos = new FileOutputStream(out);
        byte[] buf = new byte[8192];
        int n;
        try {
            while ((n = in.read(buf)) > 0) fos.write(buf, 0, n);
            fos.flush();
        } finally {
            try { fos.close(); } catch (Exception ignored) {}
            try { in.close(); } catch (Exception ignored) {}
            conn.disconnect();
        }
        return out;
    }
}

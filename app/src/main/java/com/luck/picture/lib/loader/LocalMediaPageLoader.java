package com.luck.picture.lib.loader;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.bytedance.applog.aggregation.MetricsSQLiteCacheKt;
import com.luck.picture.lib.R;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.config.SelectorConfig;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.luck.picture.lib.entity.MediaData;
import com.luck.picture.lib.interfaces.OnQueryAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryAllAlbumListener;
import com.luck.picture.lib.interfaces.OnQueryDataResultListener;
import com.luck.picture.lib.interfaces.OnQueryFilterListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import com.luck.picture.lib.utils.MediaUtils;
import com.luck.picture.lib.utils.PictureFileUtils;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SortUtils;
import com.luck.picture.lib.utils.ValueOf;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public final class LocalMediaPageLoader extends IBridgeMediaLoader {

    /* renamed from: com.luck.picture.lib.loader.LocalMediaPageLoader$1 */
    public class AnonymousClass1 extends PictureThreadUtils.SimpleTask<MediaData> {
        final /* synthetic */ long val$bucketId;
        final /* synthetic */ OnQueryDataResultListener val$listener;
        final /* synthetic */ int val$page;
        final /* synthetic */ int val$pageSize;

        public AnonymousClass1(long j, int i, int i2, OnQueryDataResultListener onQueryDataResultListener) {
            j = j;
            i = i;
            i = i2;
            onQueryDataResultListener = onQueryDataResultListener;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public MediaData doInBackground() {
            String sortOrder;
            Cursor cursorQuery;
            ArrayList<LocalMedia> arrayListLoadInAppSandboxFile;
            Cursor cursor = null;
            try {
                try {
                    boolean z = true;
                    if (SdkVersionUtils.isR()) {
                        String pageSelection = LocalMediaPageLoader.this.getPageSelection(j);
                        String[] pageSelectionArgs = LocalMediaPageLoader.this.getPageSelectionArgs(j);
                        int i = i;
                        cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, IBridgeMediaLoader.PROJECTION, MediaUtils.createQueryArgsBundle(pageSelection, pageSelectionArgs, i, (i - 1) * i, LocalMediaPageLoader.this.getSortOrder()), null);
                    } else {
                        if (i == -1) {
                            sortOrder = LocalMediaPageLoader.this.getSortOrder();
                        } else {
                            sortOrder = LocalMediaPageLoader.this.getSortOrder() + " limit " + i + " offset " + ((i - 1) * i);
                        }
                        cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, IBridgeMediaLoader.PROJECTION, LocalMediaPageLoader.this.getPageSelection(j), LocalMediaPageLoader.this.getPageSelectionArgs(j), sortOrder);
                    }
                    cursor = cursorQuery;
                    if (cursor == null) {
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return new MediaData();
                    }
                    ArrayList arrayList = new ArrayList();
                    if (cursor.getCount() > 0) {
                        cursor.moveToFirst();
                        do {
                            LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursor, false);
                            if (localMedia != null) {
                                arrayList.add(localMedia);
                            }
                        } while (cursor.moveToNext());
                    }
                    if (j == -1 && i == 1 && (arrayListLoadInAppSandboxFile = SandboxFileLoader.loadInAppSandboxFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir)) != null) {
                        arrayList.addAll(arrayListLoadInAppSandboxFile);
                        SortUtils.sortLocalMediaAddedTime(arrayList);
                    }
                    if (cursor.getCount() <= 0) {
                        z = false;
                    }
                    MediaData mediaData = new MediaData(z, arrayList);
                    if (!cursor.isClosed()) {
                        cursor.close();
                    }
                    return mediaData;
                } catch (Exception e) {
                    e.printStackTrace();
                    Log.i(IBridgeMediaLoader.TAG, "loadMedia Page Data Error: " + e.getMessage());
                    MediaData mediaData2 = new MediaData();
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return mediaData2;
                }
            } catch (Throwable th) {
                if (cursor != null && !cursor.isClosed()) {
                    cursor.close();
                }
                throw th;
            }
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public void onSuccess(MediaData mediaData) {
            PictureThreadUtils.cancel(this);
            OnQueryDataResultListener onQueryDataResultListener = onQueryDataResultListener;
            if (onQueryDataResultListener != null) {
                ArrayList<LocalMedia> arrayList = mediaData.data;
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                onQueryDataResultListener.onComplete(arrayList, mediaData.isHasNextMore);
            }
        }
    }

    /* renamed from: com.luck.picture.lib.loader.LocalMediaPageLoader$2 */
    public class AnonymousClass2 extends PictureThreadUtils.SimpleTask<LocalMediaFolder> {
        final /* synthetic */ OnQueryAlbumListener val$query;

        public AnonymousClass2(OnQueryAlbumListener onQueryAlbumListener) {
            onQueryAlbumListener = onQueryAlbumListener;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public LocalMediaFolder doInBackground() {
            return SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir);
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public void onSuccess(LocalMediaFolder localMediaFolder) {
            PictureThreadUtils.cancel(this);
            OnQueryAlbumListener onQueryAlbumListener = onQueryAlbumListener;
            if (onQueryAlbumListener != null) {
                onQueryAlbumListener.onComplete(localMediaFolder);
            }
        }
    }

    /* renamed from: com.luck.picture.lib.loader.LocalMediaPageLoader$3 */
    public class AnonymousClass3 extends PictureThreadUtils.SimpleTask<List<LocalMediaFolder>> {
        final /* synthetic */ OnQueryAllAlbumListener val$query;

        public AnonymousClass3(OnQueryAllAlbumListener onQueryAllAlbumListener) {
            onQueryAllAlbumListener = onQueryAllAlbumListener;
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public List<LocalMediaFolder> doInBackground() {
            int folderTotalNum;
            String string;
            Context context;
            int i;
            Cursor cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, LocalMediaPageLoader.this.isWithAllQuery() ? IBridgeMediaLoader.PROJECTION : IBridgeMediaLoader.ALL_PROJECTION, LocalMediaPageLoader.this.getSelection(), LocalMediaPageLoader.this.getSelectionArgs(), LocalMediaPageLoader.this.getSortOrder());
            try {
                if (cursorQuery != null) {
                    try {
                        int count = cursorQuery.getCount();
                        ArrayList<LocalMediaFolder> arrayList = new ArrayList();
                        if (count > 0) {
                            if (LocalMediaPageLoader.this.isWithAllQuery()) {
                                HashMap map = new HashMap();
                                HashSet hashSet = new HashSet();
                                while (cursorQuery.moveToNext()) {
                                    if (LocalMediaPageLoader.this.getConfig().isPageSyncAsCount) {
                                        LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursorQuery, true);
                                        if (localMedia != null) {
                                            localMedia.recycle();
                                        }
                                    }
                                    long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    Long l = (Long) map.get(Long.valueOf(j));
                                    map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                    if (!hashSet.contains(Long.valueOf(j))) {
                                        LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                        localMediaFolder.setBucketId(j);
                                        String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                        String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                        if (map.containsKey(Long.valueOf(j))) {
                                            Long l2 = (Long) map.get(Long.valueOf(j));
                                            l2.longValue();
                                            long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                            localMediaFolder.setFolderName(string2);
                                            localMediaFolder.setFolderTotalNum(ValueOf.toInt(l2));
                                            localMediaFolder.setFirstImagePath(MediaUtils.getRealPathUri(j2, string3));
                                            localMediaFolder.setFirstMimeType(string3);
                                            arrayList.add(localMediaFolder);
                                            hashSet = hashSet;
                                            hashSet.add(Long.valueOf(j));
                                        }
                                    }
                                }
                                folderTotalNum = 0;
                                for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                    int i2 = ValueOf.toInt(map.get(Long.valueOf(localMediaFolder2.getBucketId())));
                                    localMediaFolder2.setFolderTotalNum(i2);
                                    folderTotalNum += i2;
                                }
                            } else {
                                cursorQuery.moveToFirst();
                                int i3 = 0;
                                do {
                                    String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                    String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                    String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                    long j3 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                    int i4 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(MetricsSQLiteCacheKt.METRICS_COUNT));
                                    LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                    localMediaFolder3.setBucketId(j3);
                                    localMediaFolder3.setFirstImagePath(string4);
                                    localMediaFolder3.setFolderName(string5);
                                    localMediaFolder3.setFirstMimeType(string6);
                                    localMediaFolder3.setFolderTotalNum(i4);
                                    arrayList.add(localMediaFolder3);
                                    i3 += i4;
                                } while (cursorQuery.moveToNext());
                                folderTotalNum = i3;
                            }
                            LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                            LocalMediaFolder localMediaFolderLoadInAppSandboxFolderFile = SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir);
                            if (localMediaFolderLoadInAppSandboxFolderFile != null) {
                                arrayList.add(localMediaFolderLoadInAppSandboxFolderFile);
                                long jLastModified = new File(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath()).lastModified();
                                folderTotalNum += localMediaFolderLoadInAppSandboxFolderFile.getFolderTotalNum();
                                localMediaFolder4.setData(new ArrayList<>());
                                if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                    localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                                    if (jLastModified > (PictureMimeType.isContent(localMediaFolder4.getFirstImagePath()) ? new File(PictureFileUtils.getPath(LocalMediaPageLoader.this.getContext(), Uri.parse(localMediaFolder4.getFirstImagePath()))).lastModified() : new File(localMediaFolder4.getFirstImagePath()).lastModified())) {
                                        localMediaFolder4.setFirstImagePath(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath());
                                        localMediaFolder4.setFirstMimeType(localMediaFolderLoadInAppSandboxFolderFile.getFirstMimeType());
                                    }
                                }
                            } else if (cursorQuery.moveToFirst()) {
                                localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                            }
                            if (folderTotalNum != 0) {
                                SortUtils.sortFolder(arrayList);
                                localMediaFolder4.setFolderTotalNum(folderTotalNum);
                                localMediaFolder4.setBucketId(-1L);
                                if (TextUtils.isEmpty(LocalMediaPageLoader.this.getConfig().defaultAlbumName)) {
                                    if (LocalMediaPageLoader.this.getConfig().chooseMode == SelectMimeType.ofAudio()) {
                                        context = LocalMediaPageLoader.this.getContext();
                                        i = R.string.ps_all_audio;
                                    } else {
                                        context = LocalMediaPageLoader.this.getContext();
                                        i = R.string.ps_camera_roll;
                                    }
                                    string = context.getString(i);
                                } else {
                                    string = LocalMediaPageLoader.this.getConfig().defaultAlbumName;
                                }
                                localMediaFolder4.setFolderName(string);
                                arrayList.add(0, localMediaFolder4);
                                if (LocalMediaPageLoader.this.getConfig().isSyncCover && LocalMediaPageLoader.this.getConfig().chooseMode == SelectMimeType.ofAll()) {
                                    LocalMediaPageLoader.this.synchronousFirstCover(arrayList);
                                }
                                if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                }
                            } else if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                                return arrayList;
                            }
                            return arrayList;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(IBridgeMediaLoader.TAG, "loadAllMedia Data Error: " + e.getMessage());
                        if (!cursorQuery.isClosed()) {
                        }
                    }
                    if (cursorQuery != null && !cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                } else if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return new ArrayList();
            } catch (Throwable th) {
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                throw th;
            }
        }

        @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
        public void onSuccess(List<LocalMediaFolder> list) {
            PictureThreadUtils.cancel(this);
            LocalMedia.destroyPool();
            OnQueryAllAlbumListener onQueryAllAlbumListener = onQueryAllAlbumListener;
            if (onQueryAllAlbumListener != null) {
                onQueryAllAlbumListener.onComplete(list);
            }
        }
    }

    public LocalMediaPageLoader(Context context, SelectorConfig selectorConfig) {
        super(context, selectorConfig);
    }

    public static String getFirstCoverMimeType(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
    }

    public static String getFirstUri(Cursor cursor) {
        return MediaUtils.getRealPathUri(cursor.getLong(cursor.getColumnIndexOrThrow("_id")), cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
    }

    public static String getFirstUrl(Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow("_data"));
    }

    public String getPageSelection(long j) {
        String durationCondition = getDurationCondition();
        String fileSizeCondition = getFileSizeCondition();
        int i = getConfig().chooseMode;
        if (i == 0) {
            return getPageSelectionArgsForAllMediaCondition(j, getImageMimeTypeCondition(), getVideoMimeTypeCondition(), durationCondition, fileSizeCondition);
        }
        if (i == 1) {
            return getPageSelectionArgsForImageMediaCondition(j, getImageMimeTypeCondition(), fileSizeCondition);
        }
        if (i == 2) {
            return getPageSelectionArgsForVideoMediaCondition(j, getVideoMimeTypeCondition(), durationCondition, fileSizeCondition);
        }
        if (i != 3) {
            return null;
        }
        return getPageSelectionArgsForAudioMediaCondition(j, getAudioMimeTypeCondition(), durationCondition, fileSizeCondition);
    }

    public String[] getPageSelectionArgs(long j) {
        int i = getConfig().chooseMode;
        if (i == 0) {
            return j == -1 ? new String[]{String.valueOf(1), String.valueOf(3)} : new String[]{String.valueOf(1), String.valueOf(3), ValueOf.toString(Long.valueOf(j))};
        }
        if (i == 1) {
            return getSelectionArgsForPageSingleMediaType(1, j);
        }
        if (i == 2) {
            return getSelectionArgsForPageSingleMediaType(3, j);
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForPageSingleMediaType(2, j);
    }

    private static String getPageSelectionArgsForAllMediaCondition(long j, String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(" AND ");
        sb.append(str3);
        sb.append(")");
        sb.append(" AND ");
        if (j == -1) {
            sb.append(str4);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str4);
        return sb.toString();
    }

    private static String getPageSelectionArgsForAudioMediaCondition(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private static String getPageSelectionArgsForImageMediaCondition(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        if (j == -1) {
            sb.append(str);
            sb.append(") AND ");
            sb.append(str2);
            return sb.toString();
        }
        sb.append(str);
        sb.append(") AND ");
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str2);
        return sb.toString();
    }

    private static String getPageSelectionArgsForVideoMediaCondition(long j, String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str);
        sb.append(" AND ");
        sb.append(str2);
        sb.append(") AND ");
        if (j == -1) {
            sb.append(str3);
            return sb.toString();
        }
        sb.append("bucket_id");
        sb.append("=? AND ");
        sb.append(str3);
        return sb.toString();
    }

    private String getSelectionArgsForAllMediaCondition(String str, String str2, String str3, String str4) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str3);
        sb.append(" OR ");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str4);
        sb.append(" AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" AND ");
        sb.append(str2);
        if (isWithAllQuery()) {
            return sb.toString();
        }
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private String getSelectionArgsForAudioMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private String getSelectionArgsForImageMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    private static String[] getSelectionArgsForPageSingleMediaType(int i, long j) {
        return j == -1 ? new String[]{String.valueOf(i)} : new String[]{String.valueOf(i), ValueOf.toString(Long.valueOf(j))};
    }

    private String getSelectionArgsForVideoMediaCondition(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        if (isWithAllQuery()) {
            sb.append("media_type");
            sb.append("=?");
            sb.append(str2);
            sb.append(" AND ");
            sb.append(str);
            return sb.toString();
        }
        sb.append("(");
        sb.append("media_type");
        sb.append("=?");
        sb.append(str2);
        sb.append(") AND ");
        sb.append(str);
        sb.append(")");
        sb.append(" GROUP BY (bucket_id");
        return sb.toString();
    }

    public boolean isWithAllQuery() {
        if (SdkVersionUtils.isQ()) {
            return true;
        }
        return getConfig().isPageSyncAsCount;
    }

    public void synchronousFirstCover(List<LocalMediaFolder> list) throws Throwable {
        for (int i = 0; i < list.size(); i++) {
            LocalMediaFolder localMediaFolder = list.get(i);
            if (localMediaFolder != null) {
                String albumFirstCover = getAlbumFirstCover(localMediaFolder.getBucketId());
                if (!TextUtils.isEmpty(albumFirstCover)) {
                    localMediaFolder.setFirstImagePath(albumFirstCover);
                }
            }
        }
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getAlbumFirstCover(long j) throws Throwable {
        Throwable th;
        Exception exc;
        Cursor cursor;
        Cursor cursorQuery;
        Cursor cursor2 = null;
        try {
            if (SdkVersionUtils.isR()) {
                cursorQuery = getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, new String[]{"_id", "mime_type", "_data"}, MediaUtils.createQueryArgsBundle(getPageSelection(j), getPageSelectionArgs(j), 1, 0, getSortOrder()), null);
            } else {
                cursorQuery = getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, new String[]{"_id", "mime_type", "_data"}, getPageSelection(j), getPageSelectionArgs(j), getSortOrder() + " limit 1 offset 0");
            }
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.getCount() > 0) {
                        if (!cursorQuery.moveToFirst()) {
                            if (!cursorQuery.isClosed()) {
                                cursorQuery.close();
                            }
                            return null;
                        }
                        String realPathUri = SdkVersionUtils.isQ() ? MediaUtils.getRealPathUri(cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id")), cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"))) : cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                        return realPathUri;
                    }
                } catch (Exception e) {
                    cursor = cursorQuery;
                    exc = e;
                    try {
                        exc.printStackTrace();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        cursor2 = cursor;
                        if (cursor2 != null || cursor2.isClosed()) {
                            throw th;
                        }
                        cursor2.close();
                        throw th;
                    }
                } catch (Throwable th3) {
                    cursor2 = cursorQuery;
                    th = th3;
                    if (cursor2 != null) {
                        throw th;
                    }
                    throw th;
                }
            }
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.close();
            }
        } catch (Exception e2) {
            exc = e2;
            cursor = null;
        } catch (Throwable th4) {
            th = th4;
        }
        return null;
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getSelection() {
        String durationCondition = getDurationCondition();
        String fileSizeCondition = getFileSizeCondition();
        int i = getConfig().chooseMode;
        if (i == 0) {
            return getSelectionArgsForAllMediaCondition(durationCondition, fileSizeCondition, getImageMimeTypeCondition(), getVideoMimeTypeCondition());
        }
        if (i == 1) {
            return getSelectionArgsForImageMediaCondition(fileSizeCondition, getImageMimeTypeCondition());
        }
        if (i == 2) {
            return getSelectionArgsForVideoMediaCondition(durationCondition, getVideoMimeTypeCondition());
        }
        if (i != 3) {
            return null;
        }
        return getSelectionArgsForAudioMediaCondition(durationCondition, getAudioMimeTypeCondition());
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String[] getSelectionArgs() {
        int i = getConfig().chooseMode;
        if (i == 0) {
            return new String[]{String.valueOf(1), String.valueOf(3)};
        }
        if (i == 1) {
            return new String[]{String.valueOf(1)};
        }
        if (i == 2) {
            return new String[]{String.valueOf(3)};
        }
        if (i != 3) {
            return null;
        }
        return new String[]{String.valueOf(2)};
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public String getSortOrder() {
        return TextUtils.isEmpty(getConfig().sortOrder) ? "date_modified DESC" : getConfig().sortOrder;
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadAllAlbum(OnQueryAllAlbumListener<LocalMediaFolder> onQueryAllAlbumListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<List<LocalMediaFolder>>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.3
            final /* synthetic */ OnQueryAllAlbumListener val$query;

            public AnonymousClass3(OnQueryAllAlbumListener onQueryAllAlbumListener2) {
                onQueryAllAlbumListener = onQueryAllAlbumListener2;
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public List<LocalMediaFolder> doInBackground() {
                int folderTotalNum;
                String string;
                Context context;
                int i;
                Cursor cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, LocalMediaPageLoader.this.isWithAllQuery() ? IBridgeMediaLoader.PROJECTION : IBridgeMediaLoader.ALL_PROJECTION, LocalMediaPageLoader.this.getSelection(), LocalMediaPageLoader.this.getSelectionArgs(), LocalMediaPageLoader.this.getSortOrder());
                try {
                    if (cursorQuery != null) {
                        try {
                            int count = cursorQuery.getCount();
                            ArrayList<LocalMediaFolder> arrayList = new ArrayList();
                            if (count > 0) {
                                if (LocalMediaPageLoader.this.isWithAllQuery()) {
                                    HashMap map = new HashMap();
                                    HashSet hashSet = new HashSet();
                                    while (cursorQuery.moveToNext()) {
                                        if (LocalMediaPageLoader.this.getConfig().isPageSyncAsCount) {
                                            LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursorQuery, true);
                                            if (localMedia != null) {
                                                localMedia.recycle();
                                            }
                                        }
                                        long j = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                        Long l = (Long) map.get(Long.valueOf(j));
                                        map.put(Long.valueOf(j), l == null ? 1L : Long.valueOf(l.longValue() + 1));
                                        if (!hashSet.contains(Long.valueOf(j))) {
                                            LocalMediaFolder localMediaFolder = new LocalMediaFolder();
                                            localMediaFolder.setBucketId(j);
                                            String string2 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                            String string3 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                            if (map.containsKey(Long.valueOf(j))) {
                                                Long l2 = (Long) map.get(Long.valueOf(j));
                                                l2.longValue();
                                                long j2 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("_id"));
                                                localMediaFolder.setFolderName(string2);
                                                localMediaFolder.setFolderTotalNum(ValueOf.toInt(l2));
                                                localMediaFolder.setFirstImagePath(MediaUtils.getRealPathUri(j2, string3));
                                                localMediaFolder.setFirstMimeType(string3);
                                                arrayList.add(localMediaFolder);
                                                hashSet = hashSet;
                                                hashSet.add(Long.valueOf(j));
                                            }
                                        }
                                    }
                                    folderTotalNum = 0;
                                    for (LocalMediaFolder localMediaFolder2 : arrayList) {
                                        int i2 = ValueOf.toInt(map.get(Long.valueOf(localMediaFolder2.getBucketId())));
                                        localMediaFolder2.setFolderTotalNum(i2);
                                        folderTotalNum += i2;
                                    }
                                } else {
                                    cursorQuery.moveToFirst();
                                    int i3 = 0;
                                    do {
                                        String string4 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                                        String string5 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("bucket_display_name"));
                                        String string6 = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("mime_type"));
                                        long j3 = cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow("bucket_id"));
                                        int i4 = cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow(MetricsSQLiteCacheKt.METRICS_COUNT));
                                        LocalMediaFolder localMediaFolder3 = new LocalMediaFolder();
                                        localMediaFolder3.setBucketId(j3);
                                        localMediaFolder3.setFirstImagePath(string4);
                                        localMediaFolder3.setFolderName(string5);
                                        localMediaFolder3.setFirstMimeType(string6);
                                        localMediaFolder3.setFolderTotalNum(i4);
                                        arrayList.add(localMediaFolder3);
                                        i3 += i4;
                                    } while (cursorQuery.moveToNext());
                                    folderTotalNum = i3;
                                }
                                LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
                                LocalMediaFolder localMediaFolderLoadInAppSandboxFolderFile = SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir);
                                if (localMediaFolderLoadInAppSandboxFolderFile != null) {
                                    arrayList.add(localMediaFolderLoadInAppSandboxFolderFile);
                                    long jLastModified = new File(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath()).lastModified();
                                    folderTotalNum += localMediaFolderLoadInAppSandboxFolderFile.getFolderTotalNum();
                                    localMediaFolder4.setData(new ArrayList<>());
                                    if (cursorQuery.moveToFirst()) {
                                        localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                        localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                                        if (jLastModified > (PictureMimeType.isContent(localMediaFolder4.getFirstImagePath()) ? new File(PictureFileUtils.getPath(LocalMediaPageLoader.this.getContext(), Uri.parse(localMediaFolder4.getFirstImagePath()))).lastModified() : new File(localMediaFolder4.getFirstImagePath()).lastModified())) {
                                            localMediaFolder4.setFirstImagePath(localMediaFolderLoadInAppSandboxFolderFile.getFirstImagePath());
                                            localMediaFolder4.setFirstMimeType(localMediaFolderLoadInAppSandboxFolderFile.getFirstMimeType());
                                        }
                                    }
                                } else if (cursorQuery.moveToFirst()) {
                                    localMediaFolder4.setFirstImagePath(SdkVersionUtils.isQ() ? LocalMediaPageLoader.getFirstUri(cursorQuery) : LocalMediaPageLoader.getFirstUrl(cursorQuery));
                                    localMediaFolder4.setFirstMimeType(LocalMediaPageLoader.getFirstCoverMimeType(cursorQuery));
                                }
                                if (folderTotalNum != 0) {
                                    SortUtils.sortFolder(arrayList);
                                    localMediaFolder4.setFolderTotalNum(folderTotalNum);
                                    localMediaFolder4.setBucketId(-1L);
                                    if (TextUtils.isEmpty(LocalMediaPageLoader.this.getConfig().defaultAlbumName)) {
                                        if (LocalMediaPageLoader.this.getConfig().chooseMode == SelectMimeType.ofAudio()) {
                                            context = LocalMediaPageLoader.this.getContext();
                                            i = R.string.ps_all_audio;
                                        } else {
                                            context = LocalMediaPageLoader.this.getContext();
                                            i = R.string.ps_camera_roll;
                                        }
                                        string = context.getString(i);
                                    } else {
                                        string = LocalMediaPageLoader.this.getConfig().defaultAlbumName;
                                    }
                                    localMediaFolder4.setFolderName(string);
                                    arrayList.add(0, localMediaFolder4);
                                    if (LocalMediaPageLoader.this.getConfig().isSyncCover && LocalMediaPageLoader.this.getConfig().chooseMode == SelectMimeType.ofAll()) {
                                        LocalMediaPageLoader.this.synchronousFirstCover(arrayList);
                                    }
                                    if (!cursorQuery.isClosed()) {
                                        cursorQuery.close();
                                    }
                                } else if (!cursorQuery.isClosed()) {
                                    cursorQuery.close();
                                    return arrayList;
                                }
                                return arrayList;
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            Log.i(IBridgeMediaLoader.TAG, "loadAllMedia Data Error: " + e.getMessage());
                            if (!cursorQuery.isClosed()) {
                            }
                        }
                        if (cursorQuery != null && !cursorQuery.isClosed()) {
                            cursorQuery.close();
                        }
                    } else if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return new ArrayList();
                } catch (Throwable th) {
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    throw th;
                }
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(List<LocalMediaFolder> list) {
                PictureThreadUtils.cancel(this);
                LocalMedia.destroyPool();
                OnQueryAllAlbumListener onQueryAllAlbumListener2 = onQueryAllAlbumListener;
                if (onQueryAllAlbumListener2 != null) {
                    onQueryAllAlbumListener2.onComplete(list);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadOnlyInAppDirAllMedia(OnQueryAlbumListener<LocalMediaFolder> onQueryAlbumListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<LocalMediaFolder>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.2
            final /* synthetic */ OnQueryAlbumListener val$query;

            public AnonymousClass2(OnQueryAlbumListener onQueryAlbumListener2) {
                onQueryAlbumListener = onQueryAlbumListener2;
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public LocalMediaFolder doInBackground() {
                return SandboxFileLoader.loadInAppSandboxFolderFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir);
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(LocalMediaFolder localMediaFolder) {
                PictureThreadUtils.cancel(this);
                OnQueryAlbumListener onQueryAlbumListener2 = onQueryAlbumListener;
                if (onQueryAlbumListener2 != null) {
                    onQueryAlbumListener2.onComplete(localMediaFolder);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public void loadPageMediaData(long j, int i, int i2, OnQueryDataResultListener<LocalMedia> onQueryDataResultListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<MediaData>() { // from class: com.luck.picture.lib.loader.LocalMediaPageLoader.1
            final /* synthetic */ long val$bucketId;
            final /* synthetic */ OnQueryDataResultListener val$listener;
            final /* synthetic */ int val$page;
            final /* synthetic */ int val$pageSize;

            public AnonymousClass1(long j2, int i22, int i3, OnQueryDataResultListener onQueryDataResultListener2) {
                j = j2;
                i = i22;
                i = i3;
                onQueryDataResultListener = onQueryDataResultListener2;
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public MediaData doInBackground() {
                String sortOrder;
                Cursor cursorQuery;
                ArrayList<LocalMedia> arrayListLoadInAppSandboxFile;
                Cursor cursor = null;
                try {
                    try {
                        boolean z = true;
                        if (SdkVersionUtils.isR()) {
                            String pageSelection = LocalMediaPageLoader.this.getPageSelection(j);
                            String[] pageSelectionArgs = LocalMediaPageLoader.this.getPageSelectionArgs(j);
                            int i3 = i;
                            cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, IBridgeMediaLoader.PROJECTION, MediaUtils.createQueryArgsBundle(pageSelection, pageSelectionArgs, i3, (i - 1) * i3, LocalMediaPageLoader.this.getSortOrder()), null);
                        } else {
                            if (i == -1) {
                                sortOrder = LocalMediaPageLoader.this.getSortOrder();
                            } else {
                                sortOrder = LocalMediaPageLoader.this.getSortOrder() + " limit " + i + " offset " + ((i - 1) * i);
                            }
                            cursorQuery = LocalMediaPageLoader.this.getContext().getContentResolver().query(IBridgeMediaLoader.QUERY_URI, IBridgeMediaLoader.PROJECTION, LocalMediaPageLoader.this.getPageSelection(j), LocalMediaPageLoader.this.getPageSelectionArgs(j), sortOrder);
                        }
                        cursor = cursorQuery;
                        if (cursor == null) {
                            if (cursor != null && !cursor.isClosed()) {
                                cursor.close();
                            }
                            return new MediaData();
                        }
                        ArrayList arrayList = new ArrayList();
                        if (cursor.getCount() > 0) {
                            cursor.moveToFirst();
                            do {
                                LocalMedia localMedia = LocalMediaPageLoader.this.parseLocalMedia(cursor, false);
                                if (localMedia != null) {
                                    arrayList.add(localMedia);
                                }
                            } while (cursor.moveToNext());
                        }
                        if (j == -1 && i == 1 && (arrayListLoadInAppSandboxFile = SandboxFileLoader.loadInAppSandboxFile(LocalMediaPageLoader.this.getContext(), LocalMediaPageLoader.this.getConfig().sandboxDir)) != null) {
                            arrayList.addAll(arrayListLoadInAppSandboxFile);
                            SortUtils.sortLocalMediaAddedTime(arrayList);
                        }
                        if (cursor.getCount() <= 0) {
                            z = false;
                        }
                        MediaData mediaData = new MediaData(z, arrayList);
                        if (!cursor.isClosed()) {
                            cursor.close();
                        }
                        return mediaData;
                    } catch (Exception e) {
                        e.printStackTrace();
                        Log.i(IBridgeMediaLoader.TAG, "loadMedia Page Data Error: " + e.getMessage());
                        MediaData mediaData2 = new MediaData();
                        if (cursor != null && !cursor.isClosed()) {
                            cursor.close();
                        }
                        return mediaData2;
                    }
                } catch (Throwable th) {
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    throw th;
                }
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(MediaData mediaData) {
                PictureThreadUtils.cancel(this);
                OnQueryDataResultListener onQueryDataResultListener2 = onQueryDataResultListener;
                if (onQueryDataResultListener2 != null) {
                    ArrayList<LocalMedia> arrayList = mediaData.data;
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                    }
                    onQueryDataResultListener2.onComplete(arrayList, mediaData.isHasNextMore);
                }
            }
        });
    }

    @Override // com.luck.picture.lib.loader.IBridgeMediaLoader
    public LocalMedia parseLocalMedia(Cursor cursor, boolean z) throws IllegalArgumentException {
        int i;
        long j;
        String[] strArr = IBridgeMediaLoader.PROJECTION;
        int columnIndexOrThrow = cursor.getColumnIndexOrThrow(strArr[0]);
        int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(strArr[1]);
        int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow(strArr[2]);
        int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow(strArr[3]);
        int columnIndexOrThrow5 = cursor.getColumnIndexOrThrow(strArr[4]);
        int columnIndexOrThrow6 = cursor.getColumnIndexOrThrow(strArr[5]);
        int columnIndexOrThrow7 = cursor.getColumnIndexOrThrow(strArr[6]);
        int columnIndexOrThrow8 = cursor.getColumnIndexOrThrow(strArr[7]);
        int columnIndexOrThrow9 = cursor.getColumnIndexOrThrow(strArr[8]);
        int columnIndexOrThrow10 = cursor.getColumnIndexOrThrow(strArr[9]);
        int columnIndexOrThrow11 = cursor.getColumnIndexOrThrow(strArr[10]);
        int columnIndexOrThrow12 = cursor.getColumnIndexOrThrow(strArr[11]);
        long j2 = cursor.getLong(columnIndexOrThrow);
        String string = cursor.getString(columnIndexOrThrow3);
        String string2 = cursor.getString(columnIndexOrThrow2);
        String realPathUri = SdkVersionUtils.isQ() ? MediaUtils.getRealPathUri(j2, string) : string2;
        if (TextUtils.isEmpty(string)) {
            string = PictureMimeType.ofJPEG();
        }
        if (getConfig().isFilterInvalidFile) {
            if (PictureMimeType.isHasImage(string)) {
                if (!TextUtils.isEmpty(string2) && !PictureFileUtils.isImageFileExists(string2)) {
                    return null;
                }
            } else if (!PictureFileUtils.isFileExists(string2)) {
                return null;
            }
        }
        if (string.endsWith(SelectMimeType.SYSTEM_IMAGE)) {
            String mimeTypeFromMediaUrl = MediaUtils.getMimeTypeFromMediaUrl(string2);
            if (!getConfig().isGif && PictureMimeType.isHasGif(mimeTypeFromMediaUrl)) {
                return null;
            }
            string = mimeTypeFromMediaUrl;
        }
        if (string.endsWith(SelectMimeType.SYSTEM_IMAGE)) {
            return null;
        }
        if (!getConfig().isWebp && string.startsWith(PictureMimeType.ofWEBP())) {
            return null;
        }
        if (!getConfig().isBmp && PictureMimeType.isHasBmp(string)) {
            return null;
        }
        if (!getConfig().isHeic && PictureMimeType.isHasHeic(string)) {
            return null;
        }
        int i2 = cursor.getInt(columnIndexOrThrow4);
        int i3 = cursor.getInt(columnIndexOrThrow5);
        int i4 = cursor.getInt(columnIndexOrThrow12);
        if (i4 == 90 || i4 == 270) {
            i = cursor.getInt(columnIndexOrThrow5);
            i3 = cursor.getInt(columnIndexOrThrow4);
        } else {
            i = i2;
        }
        int i5 = i3;
        long j3 = cursor.getLong(columnIndexOrThrow6);
        long j4 = cursor.getLong(columnIndexOrThrow7);
        String string3 = cursor.getString(columnIndexOrThrow8);
        String string4 = cursor.getString(columnIndexOrThrow9);
        long j5 = cursor.getLong(columnIndexOrThrow10);
        long j6 = cursor.getLong(columnIndexOrThrow11);
        String urlToFileName = TextUtils.isEmpty(string4) ? PictureMimeType.getUrlToFileName(string2) : string4;
        if (getConfig().isFilterSizeDuration && j4 > 0 && j4 < 1024) {
            return null;
        }
        if (PictureMimeType.isHasVideo(string) || PictureMimeType.isHasAudio(string)) {
            if (getConfig().filterVideoMinSecond > 0) {
                j = j6;
                if (j3 < getConfig().filterVideoMinSecond) {
                    return null;
                }
            } else {
                j = j6;
            }
            if (getConfig().filterVideoMaxSecond > 0 && j3 > getConfig().filterVideoMaxSecond) {
                return null;
            }
            if (getConfig().isFilterSizeDuration && j3 <= 0) {
                return null;
            }
        } else {
            j = j6;
        }
        LocalMedia localMediaObtain = z ? LocalMedia.obtain() : LocalMedia.create();
        localMediaObtain.setId(j2);
        localMediaObtain.setBucketId(j5);
        localMediaObtain.setPath(realPathUri);
        localMediaObtain.setRealPath(string2);
        localMediaObtain.setFileName(urlToFileName);
        localMediaObtain.setParentFolderName(string3);
        localMediaObtain.setDuration(j3);
        localMediaObtain.setChooseModel(getConfig().chooseMode);
        localMediaObtain.setMimeType(string);
        localMediaObtain.setWidth(i);
        localMediaObtain.setHeight(i5);
        localMediaObtain.setSize(j4);
        localMediaObtain.setDateAddedTime(j);
        OnQueryFilterListener onQueryFilterListener = this.mConfig.onQueryFilterListener;
        if (onQueryFilterListener == null || !onQueryFilterListener.onFilter(localMediaObtain)) {
            return localMediaObtain;
        }
        return null;
    }
}

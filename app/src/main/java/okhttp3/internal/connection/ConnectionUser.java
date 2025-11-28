package okhttp3.internal.connection;

import com.unity3d.services.core.network.core.OkHttp3Client;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.Socket;
import java.util.List;
import kotlin.Metadata;
import okhttp3.Connection;
import okhttp3.Handshake;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Route;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\b\u0010\u000b\u001a\u00020\u0003H&J\u0012\u0010\f\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J\u001a\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H&J\u0018\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\b\u001a\u00020\tH&J\"\u0010\u0015\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0016\u001a\u00020\u0017H&J\u0010\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH&J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH&J\u0010\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0014H&J\u0010\u0010\u001e\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH&J\u0010\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH&J\u0010\u0010 \u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH&J\u0010\u0010!\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u001aH&J\b\u0010\"\u001a\u00020#H&J\b\u0010$\u001a\u00020#H&J\n\u0010%\u001a\u0004\u0018\u00010\u001aH&J\u0010\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(H&J\u001e\u0010)\u001a\u00020\u00032\u0006\u0010'\u001a\u00020(2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H&J\u0010\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/H&J\u001e\u00100\u001a\u00020\u00032\u0006\u0010.\u001a\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u0002020+H&¨\u00063À\u0006\u0003"}, d2 = {"Lokhttp3/internal/connection/ConnectionUser;", "", "addPlanToCancel", "", "connectPlan", "Lokhttp3/internal/connection/ConnectPlan;", "removePlanToCancel", "updateRouteDatabaseAfterSuccess", "route", "Lokhttp3/Route;", "connectStart", "secureConnectStart", "secureConnectEnd", "handshake", "Lokhttp3/Handshake;", "callConnectEnd", "protocol", "Lokhttp3/Protocol;", "connectionConnectEnd", "connection", "Lokhttp3/Connection;", "connectFailed", "e", "Ljava/io/IOException;", "connectionAcquired", "acquireConnectionNoEvents", "Lokhttp3/internal/connection/RealConnection;", "releaseConnectionNoEvents", "Ljava/net/Socket;", "connectionReleased", "connectionConnectionAcquired", "connectionConnectionReleased", "connectionConnectionClosed", "noNewExchanges", "doExtensiveHealthChecks", "", "isCanceled", "candidateConnection", "proxySelectStart", "url", "Lokhttp3/HttpUrl;", "proxySelectEnd", "proxies", "", "Ljava/net/Proxy;", "dnsStart", "socketHost", "", "dnsEnd", "result", "Ljava/net/InetAddress;", OkHttp3Client.NETWORK_CLIENT_OKHTTP}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public interface ConnectionUser {
    void acquireConnectionNoEvents(@NotNull RealConnection connection);

    void addPlanToCancel(@NotNull ConnectPlan connectPlan);

    void callConnectEnd(@NotNull Route route, @Nullable Protocol protocol);

    @Nullable
    RealConnection candidateConnection();

    void connectFailed(@NotNull Route route, @Nullable Protocol protocol, @NotNull IOException e);

    void connectStart(@NotNull Route route);

    void connectionAcquired(@NotNull Connection connection);

    void connectionConnectEnd(@NotNull Connection connection, @NotNull Route route);

    void connectionConnectionAcquired(@NotNull RealConnection connection);

    void connectionConnectionClosed(@NotNull RealConnection connection);

    void connectionConnectionReleased(@NotNull RealConnection connection);

    void connectionReleased(@NotNull Connection connection);

    void dnsEnd(@NotNull String socketHost, @NotNull List<? extends InetAddress> result);

    void dnsStart(@NotNull String socketHost);

    boolean doExtensiveHealthChecks();

    boolean isCanceled();

    void noNewExchanges(@NotNull RealConnection connection);

    void proxySelectEnd(@NotNull HttpUrl url, @NotNull List<? extends Proxy> proxies);

    void proxySelectStart(@NotNull HttpUrl url);

    @Nullable
    Socket releaseConnectionNoEvents();

    void removePlanToCancel(@NotNull ConnectPlan connectPlan);

    void secureConnectEnd(@Nullable Handshake handshake);

    void secureConnectStart();

    void updateRouteDatabaseAfterSuccess(@NotNull Route route);
}

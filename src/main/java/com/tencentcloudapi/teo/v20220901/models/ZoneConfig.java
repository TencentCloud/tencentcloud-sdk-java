/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.teo.v20220901.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ZoneConfig extends AbstractModel {

    /**
    * <p>智能加速配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SmartRouting")
    @Expose
    private SmartRoutingParameters SmartRouting;

    /**
    * <p>缓存过期时间配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Cache")
    @Expose
    private CacheConfigParameters Cache;

    /**
    * <p>浏览器缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("MaxAge")
    @Expose
    private MaxAgeParameters MaxAge;

    /**
    * <p>节点缓存键配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CacheKey")
    @Expose
    private CacheKeyConfigParameters CacheKey;

    /**
    * <p>缓存预刷新配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CachePrefresh")
    @Expose
    private CachePrefreshParameters CachePrefresh;

    /**
    * <p>离线缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OfflineCache")
    @Expose
    private OfflineCacheParameters OfflineCache;

    /**
    * <p>智能压缩配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Compression")
    @Expose
    private CompressionParameters Compression;

    /**
    * <p>访问协议强制 HTTPS 跳转配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ForceRedirectHTTPS")
    @Expose
    private ForceRedirectHTTPSParameters ForceRedirectHTTPS;

    /**
    * <p>HSTS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HSTS")
    @Expose
    private HSTSParameters HSTS;

    /**
    * <p>TLS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TLSConfig")
    @Expose
    private TLSConfigParameters TLSConfig;

    /**
    * <p>OCSP 装订配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("OCSPStapling")
    @Expose
    private OCSPStaplingParameters OCSPStapling;

    /**
    * <p>HTTP2 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("HTTP2")
    @Expose
    private HTTP2Parameters HTTP2;

    /**
    * <p>QUIC 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("QUIC")
    @Expose
    private QUICParameters QUIC;

    /**
    * <p>HTTP2 回源配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("UpstreamHTTP2")
    @Expose
    private UpstreamHTTP2Parameters UpstreamHTTP2;

    /**
    * <p>IPv6 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IPv6")
    @Expose
    private IPv6Parameters IPv6;

    /**
    * <p>WebSocket 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("WebSocket")
    @Expose
    private WebSocketParameters WebSocket;

    /**
    * <p>POST 请求传输配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PostMaxSize")
    @Expose
    private PostMaxSizeParameters PostMaxSize;

    /**
    * <p>客户端 IP 回源请求头配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClientIPHeader")
    @Expose
    private ClientIPHeaderParameters ClientIPHeader;

    /**
    * <p>回源时是否携带客户端 IP 所属地域信息的配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ClientIPCountry")
    @Expose
    private ClientIPCountryParameters ClientIPCountry;

    /**
    * <p>gRPC 协议支持配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Grpc")
    @Expose
    private GrpcParameters Grpc;

    /**
    * <p>网络错误日志记录配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("NetworkErrorLogging")
    @Expose
    private NetworkErrorLoggingParameters NetworkErrorLogging;

    /**
    * <p>中国大陆加速优化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("AccelerateMainland")
    @Expose
    private AccelerateMainlandParameters AccelerateMainland;

    /**
    * <p>标准 Debug 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StandardDebug")
    @Expose
    private StandardDebugParameters StandardDebug;

    /**
    * <p>URL 规范化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("URLNormalization")
    @Expose
    private URLNormalizationParameters URLNormalization;

    /**
     * Get <p>智能加速配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SmartRouting <p>智能加速配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SmartRoutingParameters getSmartRouting() {
        return this.SmartRouting;
    }

    /**
     * Set <p>智能加速配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SmartRouting <p>智能加速配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSmartRouting(SmartRoutingParameters SmartRouting) {
        this.SmartRouting = SmartRouting;
    }

    /**
     * Get <p>缓存过期时间配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Cache <p>缓存过期时间配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CacheConfigParameters getCache() {
        return this.Cache;
    }

    /**
     * Set <p>缓存过期时间配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Cache <p>缓存过期时间配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCache(CacheConfigParameters Cache) {
        this.Cache = Cache;
    }

    /**
     * Get <p>浏览器缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return MaxAge <p>浏览器缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MaxAgeParameters getMaxAge() {
        return this.MaxAge;
    }

    /**
     * Set <p>浏览器缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param MaxAge <p>浏览器缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setMaxAge(MaxAgeParameters MaxAge) {
        this.MaxAge = MaxAge;
    }

    /**
     * Get <p>节点缓存键配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CacheKey <p>节点缓存键配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CacheKeyConfigParameters getCacheKey() {
        return this.CacheKey;
    }

    /**
     * Set <p>节点缓存键配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CacheKey <p>节点缓存键配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCacheKey(CacheKeyConfigParameters CacheKey) {
        this.CacheKey = CacheKey;
    }

    /**
     * Get <p>缓存预刷新配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CachePrefresh <p>缓存预刷新配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CachePrefreshParameters getCachePrefresh() {
        return this.CachePrefresh;
    }

    /**
     * Set <p>缓存预刷新配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param CachePrefresh <p>缓存预刷新配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCachePrefresh(CachePrefreshParameters CachePrefresh) {
        this.CachePrefresh = CachePrefresh;
    }

    /**
     * Get <p>离线缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OfflineCache <p>离线缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public OfflineCacheParameters getOfflineCache() {
        return this.OfflineCache;
    }

    /**
     * Set <p>离线缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OfflineCache <p>离线缓存配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOfflineCache(OfflineCacheParameters OfflineCache) {
        this.OfflineCache = OfflineCache;
    }

    /**
     * Get <p>智能压缩配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Compression <p>智能压缩配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CompressionParameters getCompression() {
        return this.Compression;
    }

    /**
     * Set <p>智能压缩配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Compression <p>智能压缩配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCompression(CompressionParameters Compression) {
        this.Compression = Compression;
    }

    /**
     * Get <p>访问协议强制 HTTPS 跳转配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ForceRedirectHTTPS <p>访问协议强制 HTTPS 跳转配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ForceRedirectHTTPSParameters getForceRedirectHTTPS() {
        return this.ForceRedirectHTTPS;
    }

    /**
     * Set <p>访问协议强制 HTTPS 跳转配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ForceRedirectHTTPS <p>访问协议强制 HTTPS 跳转配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setForceRedirectHTTPS(ForceRedirectHTTPSParameters ForceRedirectHTTPS) {
        this.ForceRedirectHTTPS = ForceRedirectHTTPS;
    }

    /**
     * Get <p>HSTS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HSTS <p>HSTS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public HSTSParameters getHSTS() {
        return this.HSTS;
    }

    /**
     * Set <p>HSTS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HSTS <p>HSTS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHSTS(HSTSParameters HSTS) {
        this.HSTS = HSTS;
    }

    /**
     * Get <p>TLS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TLSConfig <p>TLS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public TLSConfigParameters getTLSConfig() {
        return this.TLSConfig;
    }

    /**
     * Set <p>TLS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TLSConfig <p>TLS 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTLSConfig(TLSConfigParameters TLSConfig) {
        this.TLSConfig = TLSConfig;
    }

    /**
     * Get <p>OCSP 装订配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return OCSPStapling <p>OCSP 装订配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public OCSPStaplingParameters getOCSPStapling() {
        return this.OCSPStapling;
    }

    /**
     * Set <p>OCSP 装订配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param OCSPStapling <p>OCSP 装订配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setOCSPStapling(OCSPStaplingParameters OCSPStapling) {
        this.OCSPStapling = OCSPStapling;
    }

    /**
     * Get <p>HTTP2 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return HTTP2 <p>HTTP2 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public HTTP2Parameters getHTTP2() {
        return this.HTTP2;
    }

    /**
     * Set <p>HTTP2 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param HTTP2 <p>HTTP2 相关配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setHTTP2(HTTP2Parameters HTTP2) {
        this.HTTP2 = HTTP2;
    }

    /**
     * Get <p>QUIC 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return QUIC <p>QUIC 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public QUICParameters getQUIC() {
        return this.QUIC;
    }

    /**
     * Set <p>QUIC 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param QUIC <p>QUIC 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setQUIC(QUICParameters QUIC) {
        this.QUIC = QUIC;
    }

    /**
     * Get <p>HTTP2 回源配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return UpstreamHTTP2 <p>HTTP2 回源配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public UpstreamHTTP2Parameters getUpstreamHTTP2() {
        return this.UpstreamHTTP2;
    }

    /**
     * Set <p>HTTP2 回源配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param UpstreamHTTP2 <p>HTTP2 回源配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setUpstreamHTTP2(UpstreamHTTP2Parameters UpstreamHTTP2) {
        this.UpstreamHTTP2 = UpstreamHTTP2;
    }

    /**
     * Get <p>IPv6 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IPv6 <p>IPv6 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public IPv6Parameters getIPv6() {
        return this.IPv6;
    }

    /**
     * Set <p>IPv6 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IPv6 <p>IPv6 访问配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIPv6(IPv6Parameters IPv6) {
        this.IPv6 = IPv6;
    }

    /**
     * Get <p>WebSocket 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return WebSocket <p>WebSocket 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public WebSocketParameters getWebSocket() {
        return this.WebSocket;
    }

    /**
     * Set <p>WebSocket 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param WebSocket <p>WebSocket 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setWebSocket(WebSocketParameters WebSocket) {
        this.WebSocket = WebSocket;
    }

    /**
     * Get <p>POST 请求传输配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PostMaxSize <p>POST 请求传输配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public PostMaxSizeParameters getPostMaxSize() {
        return this.PostMaxSize;
    }

    /**
     * Set <p>POST 请求传输配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PostMaxSize <p>POST 请求传输配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPostMaxSize(PostMaxSizeParameters PostMaxSize) {
        this.PostMaxSize = PostMaxSize;
    }

    /**
     * Get <p>客户端 IP 回源请求头配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClientIPHeader <p>客户端 IP 回源请求头配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClientIPHeaderParameters getClientIPHeader() {
        return this.ClientIPHeader;
    }

    /**
     * Set <p>客户端 IP 回源请求头配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClientIPHeader <p>客户端 IP 回源请求头配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClientIPHeader(ClientIPHeaderParameters ClientIPHeader) {
        this.ClientIPHeader = ClientIPHeader;
    }

    /**
     * Get <p>回源时是否携带客户端 IP 所属地域信息的配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ClientIPCountry <p>回源时是否携带客户端 IP 所属地域信息的配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ClientIPCountryParameters getClientIPCountry() {
        return this.ClientIPCountry;
    }

    /**
     * Set <p>回源时是否携带客户端 IP 所属地域信息的配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ClientIPCountry <p>回源时是否携带客户端 IP 所属地域信息的配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setClientIPCountry(ClientIPCountryParameters ClientIPCountry) {
        this.ClientIPCountry = ClientIPCountry;
    }

    /**
     * Get <p>gRPC 协议支持配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Grpc <p>gRPC 协议支持配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public GrpcParameters getGrpc() {
        return this.Grpc;
    }

    /**
     * Set <p>gRPC 协议支持配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Grpc <p>gRPC 协议支持配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGrpc(GrpcParameters Grpc) {
        this.Grpc = Grpc;
    }

    /**
     * Get <p>网络错误日志记录配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return NetworkErrorLogging <p>网络错误日志记录配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public NetworkErrorLoggingParameters getNetworkErrorLogging() {
        return this.NetworkErrorLogging;
    }

    /**
     * Set <p>网络错误日志记录配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param NetworkErrorLogging <p>网络错误日志记录配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setNetworkErrorLogging(NetworkErrorLoggingParameters NetworkErrorLogging) {
        this.NetworkErrorLogging = NetworkErrorLogging;
    }

    /**
     * Get <p>中国大陆加速优化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return AccelerateMainland <p>中国大陆加速优化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public AccelerateMainlandParameters getAccelerateMainland() {
        return this.AccelerateMainland;
    }

    /**
     * Set <p>中国大陆加速优化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param AccelerateMainland <p>中国大陆加速优化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setAccelerateMainland(AccelerateMainlandParameters AccelerateMainland) {
        this.AccelerateMainland = AccelerateMainland;
    }

    /**
     * Get <p>标准 Debug 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StandardDebug <p>标准 Debug 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public StandardDebugParameters getStandardDebug() {
        return this.StandardDebug;
    }

    /**
     * Set <p>标准 Debug 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StandardDebug <p>标准 Debug 配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStandardDebug(StandardDebugParameters StandardDebug) {
        this.StandardDebug = StandardDebug;
    }

    /**
     * Get <p>URL 规范化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return URLNormalization <p>URL 规范化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public URLNormalizationParameters getURLNormalization() {
        return this.URLNormalization;
    }

    /**
     * Set <p>URL 规范化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param URLNormalization <p>URL 规范化配置。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setURLNormalization(URLNormalizationParameters URLNormalization) {
        this.URLNormalization = URLNormalization;
    }

    public ZoneConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ZoneConfig(ZoneConfig source) {
        if (source.SmartRouting != null) {
            this.SmartRouting = new SmartRoutingParameters(source.SmartRouting);
        }
        if (source.Cache != null) {
            this.Cache = new CacheConfigParameters(source.Cache);
        }
        if (source.MaxAge != null) {
            this.MaxAge = new MaxAgeParameters(source.MaxAge);
        }
        if (source.CacheKey != null) {
            this.CacheKey = new CacheKeyConfigParameters(source.CacheKey);
        }
        if (source.CachePrefresh != null) {
            this.CachePrefresh = new CachePrefreshParameters(source.CachePrefresh);
        }
        if (source.OfflineCache != null) {
            this.OfflineCache = new OfflineCacheParameters(source.OfflineCache);
        }
        if (source.Compression != null) {
            this.Compression = new CompressionParameters(source.Compression);
        }
        if (source.ForceRedirectHTTPS != null) {
            this.ForceRedirectHTTPS = new ForceRedirectHTTPSParameters(source.ForceRedirectHTTPS);
        }
        if (source.HSTS != null) {
            this.HSTS = new HSTSParameters(source.HSTS);
        }
        if (source.TLSConfig != null) {
            this.TLSConfig = new TLSConfigParameters(source.TLSConfig);
        }
        if (source.OCSPStapling != null) {
            this.OCSPStapling = new OCSPStaplingParameters(source.OCSPStapling);
        }
        if (source.HTTP2 != null) {
            this.HTTP2 = new HTTP2Parameters(source.HTTP2);
        }
        if (source.QUIC != null) {
            this.QUIC = new QUICParameters(source.QUIC);
        }
        if (source.UpstreamHTTP2 != null) {
            this.UpstreamHTTP2 = new UpstreamHTTP2Parameters(source.UpstreamHTTP2);
        }
        if (source.IPv6 != null) {
            this.IPv6 = new IPv6Parameters(source.IPv6);
        }
        if (source.WebSocket != null) {
            this.WebSocket = new WebSocketParameters(source.WebSocket);
        }
        if (source.PostMaxSize != null) {
            this.PostMaxSize = new PostMaxSizeParameters(source.PostMaxSize);
        }
        if (source.ClientIPHeader != null) {
            this.ClientIPHeader = new ClientIPHeaderParameters(source.ClientIPHeader);
        }
        if (source.ClientIPCountry != null) {
            this.ClientIPCountry = new ClientIPCountryParameters(source.ClientIPCountry);
        }
        if (source.Grpc != null) {
            this.Grpc = new GrpcParameters(source.Grpc);
        }
        if (source.NetworkErrorLogging != null) {
            this.NetworkErrorLogging = new NetworkErrorLoggingParameters(source.NetworkErrorLogging);
        }
        if (source.AccelerateMainland != null) {
            this.AccelerateMainland = new AccelerateMainlandParameters(source.AccelerateMainland);
        }
        if (source.StandardDebug != null) {
            this.StandardDebug = new StandardDebugParameters(source.StandardDebug);
        }
        if (source.URLNormalization != null) {
            this.URLNormalization = new URLNormalizationParameters(source.URLNormalization);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "SmartRouting.", this.SmartRouting);
        this.setParamObj(map, prefix + "Cache.", this.Cache);
        this.setParamObj(map, prefix + "MaxAge.", this.MaxAge);
        this.setParamObj(map, prefix + "CacheKey.", this.CacheKey);
        this.setParamObj(map, prefix + "CachePrefresh.", this.CachePrefresh);
        this.setParamObj(map, prefix + "OfflineCache.", this.OfflineCache);
        this.setParamObj(map, prefix + "Compression.", this.Compression);
        this.setParamObj(map, prefix + "ForceRedirectHTTPS.", this.ForceRedirectHTTPS);
        this.setParamObj(map, prefix + "HSTS.", this.HSTS);
        this.setParamObj(map, prefix + "TLSConfig.", this.TLSConfig);
        this.setParamObj(map, prefix + "OCSPStapling.", this.OCSPStapling);
        this.setParamObj(map, prefix + "HTTP2.", this.HTTP2);
        this.setParamObj(map, prefix + "QUIC.", this.QUIC);
        this.setParamObj(map, prefix + "UpstreamHTTP2.", this.UpstreamHTTP2);
        this.setParamObj(map, prefix + "IPv6.", this.IPv6);
        this.setParamObj(map, prefix + "WebSocket.", this.WebSocket);
        this.setParamObj(map, prefix + "PostMaxSize.", this.PostMaxSize);
        this.setParamObj(map, prefix + "ClientIPHeader.", this.ClientIPHeader);
        this.setParamObj(map, prefix + "ClientIPCountry.", this.ClientIPCountry);
        this.setParamObj(map, prefix + "Grpc.", this.Grpc);
        this.setParamObj(map, prefix + "NetworkErrorLogging.", this.NetworkErrorLogging);
        this.setParamObj(map, prefix + "AccelerateMainland.", this.AccelerateMainland);
        this.setParamObj(map, prefix + "StandardDebug.", this.StandardDebug);
        this.setParamObj(map, prefix + "URLNormalization.", this.URLNormalization);

    }
}


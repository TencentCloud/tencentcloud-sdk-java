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
package com.tencentcloudapi.clb.v20180317.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateModelRequest extends AbstractModel {

    /**
    * <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p>
    */
    @SerializedName("AccessType")
    @Expose
    private String AccessType;

    /**
    * <p>模型提供商</p>
    */
    @SerializedName("ModelProvider")
    @Expose
    private String ModelProvider;

    /**
    * <p>通用模型标识列表</p>
    */
    @SerializedName("ModelIds")
    @Expose
    private ModelItem [] ModelIds;

    /**
    * <p>Key 列表</p>
    */
    @SerializedName("Keys")
    @Expose
    private KeyItem [] Keys;

    /**
    * <p>BYOK ID(在自定义模型时在部署网络后必须填写)</p>
    */
    @SerializedName("ServiceProviderId")
    @Expose
    private String ServiceProviderId;

    /**
    * <p>服务供应商(创建BYOK自定义名称)。</p>
    */
    @SerializedName("ServiceProviderName")
    @Expose
    private String ServiceProviderName;

    /**
    * <p>模型协议</p>
    */
    @SerializedName("Protocol")
    @Expose
    private String Protocol;

    /**
    * <p>API Base URL</p>
    */
    @SerializedName("ApiBase")
    @Expose
    private String ApiBase;

    /**
    * <p>多协议 Api Base URL</p>
    */
    @SerializedName("ApiBases")
    @Expose
    private ApiBaseItem [] ApiBases;

    /**
    * <p>VPC ID</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网 ID</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>转发请求时添加的Host请求头</p>
    */
    @SerializedName("HostHeader")
    @Expose
    private String HostHeader;

    /**
    * <p>标签信息</p>
    */
    @SerializedName("Tags")
    @Expose
    private TagInfo [] Tags;

    /**
    * <p>是否校验服务提供商的SSL证书</p>
    */
    @SerializedName("VerifySSL")
    @Expose
    private Boolean VerifySSL;

    /**
    * <p>健康检查配置</p>
    */
    @SerializedName("HealthCheckConfig")
    @Expose
    private ServiceProviderHealthCheckConfigInput HealthCheckConfig;

    /**
    * <p>私网管道 ID</p>
    */
    @SerializedName("CMRPrivateNetworkTunnelId")
    @Expose
    private String CMRPrivateNetworkTunnelId;

    /**
    * <p>健康检查配置</p>
    */
    @SerializedName("HealthCheckConfigs")
    @Expose
    private ServiceProviderHealthCheckConfigItemInput [] HealthCheckConfigs;

    /**
    * <p>模型输出模态</p><p>枚举值：</p><ul><li>chat： 文本</li><li>embedding： 向量</li><li>video： 视频</li><li>rerank： 重排序</li><li>realtime： 实时语音</li></ul><p>realtime 使用单端点接入，必须提供 ApiBase 和 EndpointPath；EndpointPath 以 / 开头且不超过 64 字符。不支持 ApiBases、InputModalities、HealthCheckMaxTokens 或 HealthCheckProtocol。</p>
    */
    @SerializedName("Capability")
    @Expose
    private String Capability;

    /**
    * <p>请求后缀</p>
    */
    @SerializedName("EndpointPath")
    @Expose
    private String EndpointPath;

    /**
    * <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>不传默认Public。AccessType继续按原接入类型填写，内网接入使用PublicCustom；内网文本不传ApiBases或EndpointPath。IntranetAccess时必须同时传IntranetSite。</p>
    */
    @SerializedName("ConnectionType")
    @Expose
    private String ConnectionType;

    /**
    * <p>内网接入站点，用于标识用户选择的账号站点及地域。仅ConnectionType=IntranetAccess时必填；ConnectionType=Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>服务端将中英文输入统一映射为同一站点及地域，并据此确定内网目标；不再按主账号站点或模型路由实例地域推断。取值不在上述范围内，或该站点地域未配置内网目标时，返回InvalidParameter。</p>
    */
    @SerializedName("IntranetSite")
    @Expose
    private String IntranetSite;

    /**
     * Get <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p> 
     * @return AccessType <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p>
     */
    public String getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p>
     * @param AccessType <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p>
     */
    public void setAccessType(String AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get <p>模型提供商</p> 
     * @return ModelProvider <p>模型提供商</p>
     */
    public String getModelProvider() {
        return this.ModelProvider;
    }

    /**
     * Set <p>模型提供商</p>
     * @param ModelProvider <p>模型提供商</p>
     */
    public void setModelProvider(String ModelProvider) {
        this.ModelProvider = ModelProvider;
    }

    /**
     * Get <p>通用模型标识列表</p> 
     * @return ModelIds <p>通用模型标识列表</p>
     */
    public ModelItem [] getModelIds() {
        return this.ModelIds;
    }

    /**
     * Set <p>通用模型标识列表</p>
     * @param ModelIds <p>通用模型标识列表</p>
     */
    public void setModelIds(ModelItem [] ModelIds) {
        this.ModelIds = ModelIds;
    }

    /**
     * Get <p>Key 列表</p> 
     * @return Keys <p>Key 列表</p>
     */
    public KeyItem [] getKeys() {
        return this.Keys;
    }

    /**
     * Set <p>Key 列表</p>
     * @param Keys <p>Key 列表</p>
     */
    public void setKeys(KeyItem [] Keys) {
        this.Keys = Keys;
    }

    /**
     * Get <p>BYOK ID(在自定义模型时在部署网络后必须填写)</p> 
     * @return ServiceProviderId <p>BYOK ID(在自定义模型时在部署网络后必须填写)</p>
     */
    public String getServiceProviderId() {
        return this.ServiceProviderId;
    }

    /**
     * Set <p>BYOK ID(在自定义模型时在部署网络后必须填写)</p>
     * @param ServiceProviderId <p>BYOK ID(在自定义模型时在部署网络后必须填写)</p>
     */
    public void setServiceProviderId(String ServiceProviderId) {
        this.ServiceProviderId = ServiceProviderId;
    }

    /**
     * Get <p>服务供应商(创建BYOK自定义名称)。</p> 
     * @return ServiceProviderName <p>服务供应商(创建BYOK自定义名称)。</p>
     */
    public String getServiceProviderName() {
        return this.ServiceProviderName;
    }

    /**
     * Set <p>服务供应商(创建BYOK自定义名称)。</p>
     * @param ServiceProviderName <p>服务供应商(创建BYOK自定义名称)。</p>
     */
    public void setServiceProviderName(String ServiceProviderName) {
        this.ServiceProviderName = ServiceProviderName;
    }

    /**
     * Get <p>模型协议</p> 
     * @return Protocol <p>模型协议</p>
     */
    public String getProtocol() {
        return this.Protocol;
    }

    /**
     * Set <p>模型协议</p>
     * @param Protocol <p>模型协议</p>
     */
    public void setProtocol(String Protocol) {
        this.Protocol = Protocol;
    }

    /**
     * Get <p>API Base URL</p> 
     * @return ApiBase <p>API Base URL</p>
     */
    public String getApiBase() {
        return this.ApiBase;
    }

    /**
     * Set <p>API Base URL</p>
     * @param ApiBase <p>API Base URL</p>
     */
    public void setApiBase(String ApiBase) {
        this.ApiBase = ApiBase;
    }

    /**
     * Get <p>多协议 Api Base URL</p> 
     * @return ApiBases <p>多协议 Api Base URL</p>
     */
    public ApiBaseItem [] getApiBases() {
        return this.ApiBases;
    }

    /**
     * Set <p>多协议 Api Base URL</p>
     * @param ApiBases <p>多协议 Api Base URL</p>
     */
    public void setApiBases(ApiBaseItem [] ApiBases) {
        this.ApiBases = ApiBases;
    }

    /**
     * Get <p>VPC ID</p> 
     * @return VpcId <p>VPC ID</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VPC ID</p>
     * @param VpcId <p>VPC ID</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网 ID</p> 
     * @return SubnetId <p>子网 ID</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网 ID</p>
     * @param SubnetId <p>子网 ID</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>转发请求时添加的Host请求头</p> 
     * @return HostHeader <p>转发请求时添加的Host请求头</p>
     */
    public String getHostHeader() {
        return this.HostHeader;
    }

    /**
     * Set <p>转发请求时添加的Host请求头</p>
     * @param HostHeader <p>转发请求时添加的Host请求头</p>
     */
    public void setHostHeader(String HostHeader) {
        this.HostHeader = HostHeader;
    }

    /**
     * Get <p>标签信息</p> 
     * @return Tags <p>标签信息</p>
     */
    public TagInfo [] getTags() {
        return this.Tags;
    }

    /**
     * Set <p>标签信息</p>
     * @param Tags <p>标签信息</p>
     */
    public void setTags(TagInfo [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get <p>是否校验服务提供商的SSL证书</p> 
     * @return VerifySSL <p>是否校验服务提供商的SSL证书</p>
     */
    public Boolean getVerifySSL() {
        return this.VerifySSL;
    }

    /**
     * Set <p>是否校验服务提供商的SSL证书</p>
     * @param VerifySSL <p>是否校验服务提供商的SSL证书</p>
     */
    public void setVerifySSL(Boolean VerifySSL) {
        this.VerifySSL = VerifySSL;
    }

    /**
     * Get <p>健康检查配置</p> 
     * @return HealthCheckConfig <p>健康检查配置</p>
     */
    public ServiceProviderHealthCheckConfigInput getHealthCheckConfig() {
        return this.HealthCheckConfig;
    }

    /**
     * Set <p>健康检查配置</p>
     * @param HealthCheckConfig <p>健康检查配置</p>
     */
    public void setHealthCheckConfig(ServiceProviderHealthCheckConfigInput HealthCheckConfig) {
        this.HealthCheckConfig = HealthCheckConfig;
    }

    /**
     * Get <p>私网管道 ID</p> 
     * @return CMRPrivateNetworkTunnelId <p>私网管道 ID</p>
     */
    public String getCMRPrivateNetworkTunnelId() {
        return this.CMRPrivateNetworkTunnelId;
    }

    /**
     * Set <p>私网管道 ID</p>
     * @param CMRPrivateNetworkTunnelId <p>私网管道 ID</p>
     */
    public void setCMRPrivateNetworkTunnelId(String CMRPrivateNetworkTunnelId) {
        this.CMRPrivateNetworkTunnelId = CMRPrivateNetworkTunnelId;
    }

    /**
     * Get <p>健康检查配置</p> 
     * @return HealthCheckConfigs <p>健康检查配置</p>
     */
    public ServiceProviderHealthCheckConfigItemInput [] getHealthCheckConfigs() {
        return this.HealthCheckConfigs;
    }

    /**
     * Set <p>健康检查配置</p>
     * @param HealthCheckConfigs <p>健康检查配置</p>
     */
    public void setHealthCheckConfigs(ServiceProviderHealthCheckConfigItemInput [] HealthCheckConfigs) {
        this.HealthCheckConfigs = HealthCheckConfigs;
    }

    /**
     * Get <p>模型输出模态</p><p>枚举值：</p><ul><li>chat： 文本</li><li>embedding： 向量</li><li>video： 视频</li><li>rerank： 重排序</li><li>realtime： 实时语音</li></ul><p>realtime 使用单端点接入，必须提供 ApiBase 和 EndpointPath；EndpointPath 以 / 开头且不超过 64 字符。不支持 ApiBases、InputModalities、HealthCheckMaxTokens 或 HealthCheckProtocol。</p> 
     * @return Capability <p>模型输出模态</p><p>枚举值：</p><ul><li>chat： 文本</li><li>embedding： 向量</li><li>video： 视频</li><li>rerank： 重排序</li><li>realtime： 实时语音</li></ul><p>realtime 使用单端点接入，必须提供 ApiBase 和 EndpointPath；EndpointPath 以 / 开头且不超过 64 字符。不支持 ApiBases、InputModalities、HealthCheckMaxTokens 或 HealthCheckProtocol。</p>
     */
    public String getCapability() {
        return this.Capability;
    }

    /**
     * Set <p>模型输出模态</p><p>枚举值：</p><ul><li>chat： 文本</li><li>embedding： 向量</li><li>video： 视频</li><li>rerank： 重排序</li><li>realtime： 实时语音</li></ul><p>realtime 使用单端点接入，必须提供 ApiBase 和 EndpointPath；EndpointPath 以 / 开头且不超过 64 字符。不支持 ApiBases、InputModalities、HealthCheckMaxTokens 或 HealthCheckProtocol。</p>
     * @param Capability <p>模型输出模态</p><p>枚举值：</p><ul><li>chat： 文本</li><li>embedding： 向量</li><li>video： 视频</li><li>rerank： 重排序</li><li>realtime： 实时语音</li></ul><p>realtime 使用单端点接入，必须提供 ApiBase 和 EndpointPath；EndpointPath 以 / 开头且不超过 64 字符。不支持 ApiBases、InputModalities、HealthCheckMaxTokens 或 HealthCheckProtocol。</p>
     */
    public void setCapability(String Capability) {
        this.Capability = Capability;
    }

    /**
     * Get <p>请求后缀</p> 
     * @return EndpointPath <p>请求后缀</p>
     */
    public String getEndpointPath() {
        return this.EndpointPath;
    }

    /**
     * Set <p>请求后缀</p>
     * @param EndpointPath <p>请求后缀</p>
     */
    public void setEndpointPath(String EndpointPath) {
        this.EndpointPath = EndpointPath;
    }

    /**
     * Get <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>不传默认Public。AccessType继续按原接入类型填写，内网接入使用PublicCustom；内网文本不传ApiBases或EndpointPath。IntranetAccess时必须同时传IntranetSite。</p> 
     * @return ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>不传默认Public。AccessType继续按原接入类型填写，内网接入使用PublicCustom；内网文本不传ApiBases或EndpointPath。IntranetAccess时必须同时传IntranetSite。</p>
     */
    public String getConnectionType() {
        return this.ConnectionType;
    }

    /**
     * Set <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>不传默认Public。AccessType继续按原接入类型填写，内网接入使用PublicCustom；内网文本不传ApiBases或EndpointPath。IntranetAccess时必须同时传IntranetSite。</p>
     * @param ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>不传默认Public。AccessType继续按原接入类型填写，内网接入使用PublicCustom；内网文本不传ApiBases或EndpointPath。IntranetAccess时必须同时传IntranetSite。</p>
     */
    public void setConnectionType(String ConnectionType) {
        this.ConnectionType = ConnectionType;
    }

    /**
     * Get <p>内网接入站点，用于标识用户选择的账号站点及地域。仅ConnectionType=IntranetAccess时必填；ConnectionType=Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>服务端将中英文输入统一映射为同一站点及地域，并据此确定内网目标；不再按主账号站点或模型路由实例地域推断。取值不在上述范围内，或该站点地域未配置内网目标时，返回InvalidParameter。</p> 
     * @return IntranetSite <p>内网接入站点，用于标识用户选择的账号站点及地域。仅ConnectionType=IntranetAccess时必填；ConnectionType=Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>服务端将中英文输入统一映射为同一站点及地域，并据此确定内网目标；不再按主账号站点或模型路由实例地域推断。取值不在上述范围内，或该站点地域未配置内网目标时，返回InvalidParameter。</p>
     */
    public String getIntranetSite() {
        return this.IntranetSite;
    }

    /**
     * Set <p>内网接入站点，用于标识用户选择的账号站点及地域。仅ConnectionType=IntranetAccess时必填；ConnectionType=Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>服务端将中英文输入统一映射为同一站点及地域，并据此确定内网目标；不再按主账号站点或模型路由实例地域推断。取值不在上述范围内，或该站点地域未配置内网目标时，返回InvalidParameter。</p>
     * @param IntranetSite <p>内网接入站点，用于标识用户选择的账号站点及地域。仅ConnectionType=IntranetAccess时必填；ConnectionType=Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>服务端将中英文输入统一映射为同一站点及地域，并据此确定内网目标；不再按主账号站点或模型路由实例地域推断。取值不在上述范围内，或该站点地域未配置内网目标时，返回InvalidParameter。</p>
     */
    public void setIntranetSite(String IntranetSite) {
        this.IntranetSite = IntranetSite;
    }

    public CreateModelRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateModelRequest(CreateModelRequest source) {
        if (source.AccessType != null) {
            this.AccessType = new String(source.AccessType);
        }
        if (source.ModelProvider != null) {
            this.ModelProvider = new String(source.ModelProvider);
        }
        if (source.ModelIds != null) {
            this.ModelIds = new ModelItem[source.ModelIds.length];
            for (int i = 0; i < source.ModelIds.length; i++) {
                this.ModelIds[i] = new ModelItem(source.ModelIds[i]);
            }
        }
        if (source.Keys != null) {
            this.Keys = new KeyItem[source.Keys.length];
            for (int i = 0; i < source.Keys.length; i++) {
                this.Keys[i] = new KeyItem(source.Keys[i]);
            }
        }
        if (source.ServiceProviderId != null) {
            this.ServiceProviderId = new String(source.ServiceProviderId);
        }
        if (source.ServiceProviderName != null) {
            this.ServiceProviderName = new String(source.ServiceProviderName);
        }
        if (source.Protocol != null) {
            this.Protocol = new String(source.Protocol);
        }
        if (source.ApiBase != null) {
            this.ApiBase = new String(source.ApiBase);
        }
        if (source.ApiBases != null) {
            this.ApiBases = new ApiBaseItem[source.ApiBases.length];
            for (int i = 0; i < source.ApiBases.length; i++) {
                this.ApiBases[i] = new ApiBaseItem(source.ApiBases[i]);
            }
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.HostHeader != null) {
            this.HostHeader = new String(source.HostHeader);
        }
        if (source.Tags != null) {
            this.Tags = new TagInfo[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new TagInfo(source.Tags[i]);
            }
        }
        if (source.VerifySSL != null) {
            this.VerifySSL = new Boolean(source.VerifySSL);
        }
        if (source.HealthCheckConfig != null) {
            this.HealthCheckConfig = new ServiceProviderHealthCheckConfigInput(source.HealthCheckConfig);
        }
        if (source.CMRPrivateNetworkTunnelId != null) {
            this.CMRPrivateNetworkTunnelId = new String(source.CMRPrivateNetworkTunnelId);
        }
        if (source.HealthCheckConfigs != null) {
            this.HealthCheckConfigs = new ServiceProviderHealthCheckConfigItemInput[source.HealthCheckConfigs.length];
            for (int i = 0; i < source.HealthCheckConfigs.length; i++) {
                this.HealthCheckConfigs[i] = new ServiceProviderHealthCheckConfigItemInput(source.HealthCheckConfigs[i]);
            }
        }
        if (source.Capability != null) {
            this.Capability = new String(source.Capability);
        }
        if (source.EndpointPath != null) {
            this.EndpointPath = new String(source.EndpointPath);
        }
        if (source.ConnectionType != null) {
            this.ConnectionType = new String(source.ConnectionType);
        }
        if (source.IntranetSite != null) {
            this.IntranetSite = new String(source.IntranetSite);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "ModelProvider", this.ModelProvider);
        this.setParamArrayObj(map, prefix + "ModelIds.", this.ModelIds);
        this.setParamArrayObj(map, prefix + "Keys.", this.Keys);
        this.setParamSimple(map, prefix + "ServiceProviderId", this.ServiceProviderId);
        this.setParamSimple(map, prefix + "ServiceProviderName", this.ServiceProviderName);
        this.setParamSimple(map, prefix + "Protocol", this.Protocol);
        this.setParamSimple(map, prefix + "ApiBase", this.ApiBase);
        this.setParamArrayObj(map, prefix + "ApiBases.", this.ApiBases);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "HostHeader", this.HostHeader);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamSimple(map, prefix + "VerifySSL", this.VerifySSL);
        this.setParamObj(map, prefix + "HealthCheckConfig.", this.HealthCheckConfig);
        this.setParamSimple(map, prefix + "CMRPrivateNetworkTunnelId", this.CMRPrivateNetworkTunnelId);
        this.setParamArrayObj(map, prefix + "HealthCheckConfigs.", this.HealthCheckConfigs);
        this.setParamSimple(map, prefix + "Capability", this.Capability);
        this.setParamSimple(map, prefix + "EndpointPath", this.EndpointPath);
        this.setParamSimple(map, prefix + "ConnectionType", this.ConnectionType);
        this.setParamSimple(map, prefix + "IntranetSite", this.IntranetSite);

    }
}


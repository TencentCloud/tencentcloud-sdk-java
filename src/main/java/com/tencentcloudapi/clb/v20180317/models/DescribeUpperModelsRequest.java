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

public class DescribeUpperModelsRequest extends AbstractModel {

    /**
    * <p>接入类型：PublicBYOK/PublicCustom/PrivateCustom</p>
    */
    @SerializedName("AccessType")
    @Expose
    private String AccessType;

    /**
    * <p>上游 Provider API 地址</p><p>示例：https://api.moonshot.cn</p>
    */
    @SerializedName("ApiBase")
    @Expose
    private String ApiBase;

    /**
    * <p>上游 Provider API Key</p><p>用于鉴权访问上游模型列表接口</p>
    */
    @SerializedName("ApiKey")
    @Expose
    private String ApiKey;

    /**
    * <p>自定义 Host Header，可选</p><p>仅 VPC 内网场景需要，用于指定请求的 Host 头</p>
    */
    @SerializedName("HostHeader")
    @Expose
    private String HostHeader;

    /**
    * <p>Key Id 配合ServiceProviderId一同输入，不指定则默认选用最近创建的Key</p>
    */
    @SerializedName("KeyId")
    @Expose
    private String KeyId;

    /**
    * <p>模型列表端点路径，可选</p><p>默认值：/v1/models</p>
    */
    @SerializedName("ModelPath")
    @Expose
    private String ModelPath;

    /**
    * <p>模型协议</p>
    */
    @SerializedName("ModelProtocol")
    @Expose
    private String ModelProtocol;

    /**
    * <p>模型提供商</p>
    */
    @SerializedName("ModelProvider")
    @Expose
    private String ModelProvider;

    /**
    * <p>BYOK 业务 ID，可选</p><p>格式：byok-xxxxxxxx，预留参数</p>
    */
    @SerializedName("ServiceProviderId")
    @Expose
    private String ServiceProviderId;

    /**
    * <p>    CMR 私网管道ID </p>
    */
    @SerializedName("CMRPrivateNetworkTunnelId")
    @Expose
    private String CMRPrivateNetworkTunnelId;

    /**
    * <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前查询内网模型时，须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ApiKey及IntranetSite。服务端根据IntranetSite选择的站点与地域确定目标，目录路径固定，无需提供ModelPath。</p>
    */
    @SerializedName("ConnectionType")
    @Expose
    private String ConnectionType;

    /**
    * <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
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
     * Get <p>上游 Provider API 地址</p><p>示例：https://api.moonshot.cn</p> 
     * @return ApiBase <p>上游 Provider API 地址</p><p>示例：https://api.moonshot.cn</p>
     */
    public String getApiBase() {
        return this.ApiBase;
    }

    /**
     * Set <p>上游 Provider API 地址</p><p>示例：https://api.moonshot.cn</p>
     * @param ApiBase <p>上游 Provider API 地址</p><p>示例：https://api.moonshot.cn</p>
     */
    public void setApiBase(String ApiBase) {
        this.ApiBase = ApiBase;
    }

    /**
     * Get <p>上游 Provider API Key</p><p>用于鉴权访问上游模型列表接口</p> 
     * @return ApiKey <p>上游 Provider API Key</p><p>用于鉴权访问上游模型列表接口</p>
     */
    public String getApiKey() {
        return this.ApiKey;
    }

    /**
     * Set <p>上游 Provider API Key</p><p>用于鉴权访问上游模型列表接口</p>
     * @param ApiKey <p>上游 Provider API Key</p><p>用于鉴权访问上游模型列表接口</p>
     */
    public void setApiKey(String ApiKey) {
        this.ApiKey = ApiKey;
    }

    /**
     * Get <p>自定义 Host Header，可选</p><p>仅 VPC 内网场景需要，用于指定请求的 Host 头</p> 
     * @return HostHeader <p>自定义 Host Header，可选</p><p>仅 VPC 内网场景需要，用于指定请求的 Host 头</p>
     */
    public String getHostHeader() {
        return this.HostHeader;
    }

    /**
     * Set <p>自定义 Host Header，可选</p><p>仅 VPC 内网场景需要，用于指定请求的 Host 头</p>
     * @param HostHeader <p>自定义 Host Header，可选</p><p>仅 VPC 内网场景需要，用于指定请求的 Host 头</p>
     */
    public void setHostHeader(String HostHeader) {
        this.HostHeader = HostHeader;
    }

    /**
     * Get <p>Key Id 配合ServiceProviderId一同输入，不指定则默认选用最近创建的Key</p> 
     * @return KeyId <p>Key Id 配合ServiceProviderId一同输入，不指定则默认选用最近创建的Key</p>
     */
    public String getKeyId() {
        return this.KeyId;
    }

    /**
     * Set <p>Key Id 配合ServiceProviderId一同输入，不指定则默认选用最近创建的Key</p>
     * @param KeyId <p>Key Id 配合ServiceProviderId一同输入，不指定则默认选用最近创建的Key</p>
     */
    public void setKeyId(String KeyId) {
        this.KeyId = KeyId;
    }

    /**
     * Get <p>模型列表端点路径，可选</p><p>默认值：/v1/models</p> 
     * @return ModelPath <p>模型列表端点路径，可选</p><p>默认值：/v1/models</p>
     */
    public String getModelPath() {
        return this.ModelPath;
    }

    /**
     * Set <p>模型列表端点路径，可选</p><p>默认值：/v1/models</p>
     * @param ModelPath <p>模型列表端点路径，可选</p><p>默认值：/v1/models</p>
     */
    public void setModelPath(String ModelPath) {
        this.ModelPath = ModelPath;
    }

    /**
     * Get <p>模型协议</p> 
     * @return ModelProtocol <p>模型协议</p>
     */
    public String getModelProtocol() {
        return this.ModelProtocol;
    }

    /**
     * Set <p>模型协议</p>
     * @param ModelProtocol <p>模型协议</p>
     */
    public void setModelProtocol(String ModelProtocol) {
        this.ModelProtocol = ModelProtocol;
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
     * Get <p>BYOK 业务 ID，可选</p><p>格式：byok-xxxxxxxx，预留参数</p> 
     * @return ServiceProviderId <p>BYOK 业务 ID，可选</p><p>格式：byok-xxxxxxxx，预留参数</p>
     */
    public String getServiceProviderId() {
        return this.ServiceProviderId;
    }

    /**
     * Set <p>BYOK 业务 ID，可选</p><p>格式：byok-xxxxxxxx，预留参数</p>
     * @param ServiceProviderId <p>BYOK 业务 ID，可选</p><p>格式：byok-xxxxxxxx，预留参数</p>
     */
    public void setServiceProviderId(String ServiceProviderId) {
        this.ServiceProviderId = ServiceProviderId;
    }

    /**
     * Get <p>    CMR 私网管道ID </p> 
     * @return CMRPrivateNetworkTunnelId <p>    CMR 私网管道ID </p>
     */
    public String getCMRPrivateNetworkTunnelId() {
        return this.CMRPrivateNetworkTunnelId;
    }

    /**
     * Set <p>    CMR 私网管道ID </p>
     * @param CMRPrivateNetworkTunnelId <p>    CMR 私网管道ID </p>
     */
    public void setCMRPrivateNetworkTunnelId(String CMRPrivateNetworkTunnelId) {
        this.CMRPrivateNetworkTunnelId = CMRPrivateNetworkTunnelId;
    }

    /**
     * Get <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前查询内网模型时，须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ApiKey及IntranetSite。服务端根据IntranetSite选择的站点与地域确定目标，目录路径固定，无需提供ModelPath。</p> 
     * @return ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前查询内网模型时，须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ApiKey及IntranetSite。服务端根据IntranetSite选择的站点与地域确定目标，目录路径固定，无需提供ModelPath。</p>
     */
    public String getConnectionType() {
        return this.ConnectionType;
    }

    /**
     * Set <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前查询内网模型时，须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ApiKey及IntranetSite。服务端根据IntranetSite选择的站点与地域确定目标，目录路径固定，无需提供ModelPath。</p>
     * @param ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前查询内网模型时，须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ApiKey及IntranetSite。服务端根据IntranetSite选择的站点与地域确定目标，目录路径固定，无需提供ModelPath。</p>
     */
    public void setConnectionType(String ConnectionType) {
        this.ConnectionType = ConnectionType;
    }

    /**
     * Get <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p> 
     * @return IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public String getIntranetSite() {
        return this.IntranetSite;
    }

    /**
     * Set <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     * @param IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public void setIntranetSite(String IntranetSite) {
        this.IntranetSite = IntranetSite;
    }

    public DescribeUpperModelsRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeUpperModelsRequest(DescribeUpperModelsRequest source) {
        if (source.AccessType != null) {
            this.AccessType = new String(source.AccessType);
        }
        if (source.ApiBase != null) {
            this.ApiBase = new String(source.ApiBase);
        }
        if (source.ApiKey != null) {
            this.ApiKey = new String(source.ApiKey);
        }
        if (source.HostHeader != null) {
            this.HostHeader = new String(source.HostHeader);
        }
        if (source.KeyId != null) {
            this.KeyId = new String(source.KeyId);
        }
        if (source.ModelPath != null) {
            this.ModelPath = new String(source.ModelPath);
        }
        if (source.ModelProtocol != null) {
            this.ModelProtocol = new String(source.ModelProtocol);
        }
        if (source.ModelProvider != null) {
            this.ModelProvider = new String(source.ModelProvider);
        }
        if (source.ServiceProviderId != null) {
            this.ServiceProviderId = new String(source.ServiceProviderId);
        }
        if (source.CMRPrivateNetworkTunnelId != null) {
            this.CMRPrivateNetworkTunnelId = new String(source.CMRPrivateNetworkTunnelId);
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
        this.setParamSimple(map, prefix + "ApiBase", this.ApiBase);
        this.setParamSimple(map, prefix + "ApiKey", this.ApiKey);
        this.setParamSimple(map, prefix + "HostHeader", this.HostHeader);
        this.setParamSimple(map, prefix + "KeyId", this.KeyId);
        this.setParamSimple(map, prefix + "ModelPath", this.ModelPath);
        this.setParamSimple(map, prefix + "ModelProtocol", this.ModelProtocol);
        this.setParamSimple(map, prefix + "ModelProvider", this.ModelProvider);
        this.setParamSimple(map, prefix + "ServiceProviderId", this.ServiceProviderId);
        this.setParamSimple(map, prefix + "CMRPrivateNetworkTunnelId", this.CMRPrivateNetworkTunnelId);
        this.setParamSimple(map, prefix + "ConnectionType", this.ConnectionType);
        this.setParamSimple(map, prefix + "IntranetSite", this.IntranetSite);

    }
}


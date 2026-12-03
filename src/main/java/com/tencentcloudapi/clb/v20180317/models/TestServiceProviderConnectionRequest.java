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

public class TestServiceProviderConnectionRequest extends AbstractModel {

    /**
    * <p>需要探测的模型列表</p><p>入参限制：上限为20个模型</p>
    */
    @SerializedName("Models")
    @Expose
    private String [] Models;

    /**
    * <p>需要探测的Key</p>
    */
    @SerializedName("ProviderKey")
    @Expose
    private String ProviderKey;

    /**
    * <p>需要探测的KeyId，和ProviderKey二者传一个即可</p>
    */
    @SerializedName("ProviderKeyId")
    @Expose
    private String ProviderKeyId;

    /**
    * <p>BYOK类型，当ProviderKey存在时必传</p>
    */
    @SerializedName("AccessType")
    @Expose
    private String AccessType;

    /**
    * <p>模型的厂商</p>
    */
    @SerializedName("ModelProvider")
    @Expose
    private String ModelProvider;

    /**
    * <p>模型厂商协议，当ProviderKey存在时必传</p>
    */
    @SerializedName("ModelProtocol")
    @Expose
    private String ModelProtocol;

    /**
    * <p>BYOK类型，当AccessType为PublicCustom时生效</p><p>ConnectionType为IntranetAccess时不传，由平台确定内网地址。</p>
    */
    @SerializedName("ApiBase")
    @Expose
    private String ApiBase;

    /**
    * <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p>
    */
    @SerializedName("HostHeader")
    @Expose
    private String HostHeader;

    /**
    * <p>BYOK的ID，当AccessType为PrivateCustom时生效</p>
    */
    @SerializedName("ServiceProviderId")
    @Expose
    private String ServiceProviderId;

    /**
    * <p>是否校验服务提供商的SSL证书</p><p>默认值：AccessType取值为：</p><ul><li>PublicBYOK时，该参数无效；</li><li>PublicCustom时，该参数默认为true；</li><li>PrivateCustom时，该参数默认为false；</li></ul>
    */
    @SerializedName("VerifySSL")
    @Expose
    private Boolean VerifySSL;

    /**
    * <p>健康检查协议</p><p>枚举值：</p><ul><li>chat： 表示/chat/completion协议</li><li>messages： 表示/v1/messages协议</li><li>responses： 表示/responses协议</li></ul>
    */
    @SerializedName("HealthCheckProtocol")
    @Expose
    private String HealthCheckProtocol;

    /**
    * <p>    CMR 私网管道ID </p>
    */
    @SerializedName("CMRPrivateNetworkTunnelId")
    @Expose
    private String CMRPrivateNetworkTunnelId;

    /**
    * <p>对应模型的能力</p><p>枚举值：</p><ul><li>chat： 生文能力</li><li>embedding： 向量能力</li><li>rerank： 重排序能力</li><li>video： 生视频能力</li><li>realtime： 实时语音能力</li></ul><p>realtime 使用 ApiBase 与 EndpointPath 单端点配置，EndpointPath 必填，不支持 HealthCheckProtocol。默认采用 Model 健康检查，也可采用 Service 方式。</p>
    */
    @SerializedName("Capability")
    @Expose
    private String Capability;

    /**
    * <p>端点路径</p>
    */
    @SerializedName("EndpointPath")
    @Expose
    private String EndpointPath;

    /**
    * <p>健康检查方式</p><p>枚举值：</p><ul><li>Service： 探测服务可用性</li><li>Model： 探测模型可用性</li></ul>
    */
    @SerializedName("HealthCheckMethod")
    @Expose
    private String HealthCheckMethod;

    /**
    * <p>健康检查路径。仅HealthCheckMethod为Service时生效。</p>
    */
    @SerializedName("HealthCheckPath")
    @Expose
    private String HealthCheckPath;

    /**
    * <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网测试须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ProviderKey、Models及IntranetSite；文本协议通过已有HealthCheckProtocol选择，无需填写EndpointPath。Service探测路径由平台确定，无需填写HealthCheckPath。</p>
    */
    @SerializedName("ConnectionType")
    @Expose
    private String ConnectionType;

    /**
    * <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId或ProviderKeyId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
    */
    @SerializedName("IntranetSite")
    @Expose
    private String IntranetSite;

    /**
     * Get <p>需要探测的模型列表</p><p>入参限制：上限为20个模型</p> 
     * @return Models <p>需要探测的模型列表</p><p>入参限制：上限为20个模型</p>
     */
    public String [] getModels() {
        return this.Models;
    }

    /**
     * Set <p>需要探测的模型列表</p><p>入参限制：上限为20个模型</p>
     * @param Models <p>需要探测的模型列表</p><p>入参限制：上限为20个模型</p>
     */
    public void setModels(String [] Models) {
        this.Models = Models;
    }

    /**
     * Get <p>需要探测的Key</p> 
     * @return ProviderKey <p>需要探测的Key</p>
     */
    public String getProviderKey() {
        return this.ProviderKey;
    }

    /**
     * Set <p>需要探测的Key</p>
     * @param ProviderKey <p>需要探测的Key</p>
     */
    public void setProviderKey(String ProviderKey) {
        this.ProviderKey = ProviderKey;
    }

    /**
     * Get <p>需要探测的KeyId，和ProviderKey二者传一个即可</p> 
     * @return ProviderKeyId <p>需要探测的KeyId，和ProviderKey二者传一个即可</p>
     */
    public String getProviderKeyId() {
        return this.ProviderKeyId;
    }

    /**
     * Set <p>需要探测的KeyId，和ProviderKey二者传一个即可</p>
     * @param ProviderKeyId <p>需要探测的KeyId，和ProviderKey二者传一个即可</p>
     */
    public void setProviderKeyId(String ProviderKeyId) {
        this.ProviderKeyId = ProviderKeyId;
    }

    /**
     * Get <p>BYOK类型，当ProviderKey存在时必传</p> 
     * @return AccessType <p>BYOK类型，当ProviderKey存在时必传</p>
     */
    public String getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>BYOK类型，当ProviderKey存在时必传</p>
     * @param AccessType <p>BYOK类型，当ProviderKey存在时必传</p>
     */
    public void setAccessType(String AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get <p>模型的厂商</p> 
     * @return ModelProvider <p>模型的厂商</p>
     */
    public String getModelProvider() {
        return this.ModelProvider;
    }

    /**
     * Set <p>模型的厂商</p>
     * @param ModelProvider <p>模型的厂商</p>
     */
    public void setModelProvider(String ModelProvider) {
        this.ModelProvider = ModelProvider;
    }

    /**
     * Get <p>模型厂商协议，当ProviderKey存在时必传</p> 
     * @return ModelProtocol <p>模型厂商协议，当ProviderKey存在时必传</p>
     */
    public String getModelProtocol() {
        return this.ModelProtocol;
    }

    /**
     * Set <p>模型厂商协议，当ProviderKey存在时必传</p>
     * @param ModelProtocol <p>模型厂商协议，当ProviderKey存在时必传</p>
     */
    public void setModelProtocol(String ModelProtocol) {
        this.ModelProtocol = ModelProtocol;
    }

    /**
     * Get <p>BYOK类型，当AccessType为PublicCustom时生效</p><p>ConnectionType为IntranetAccess时不传，由平台确定内网地址。</p> 
     * @return ApiBase <p>BYOK类型，当AccessType为PublicCustom时生效</p><p>ConnectionType为IntranetAccess时不传，由平台确定内网地址。</p>
     */
    public String getApiBase() {
        return this.ApiBase;
    }

    /**
     * Set <p>BYOK类型，当AccessType为PublicCustom时生效</p><p>ConnectionType为IntranetAccess时不传，由平台确定内网地址。</p>
     * @param ApiBase <p>BYOK类型，当AccessType为PublicCustom时生效</p><p>ConnectionType为IntranetAccess时不传，由平台确定内网地址。</p>
     */
    public void setApiBase(String ApiBase) {
        this.ApiBase = ApiBase;
    }

    /**
     * Get <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p> 
     * @return HostHeader <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p>
     */
    public String getHostHeader() {
        return this.HostHeader;
    }

    /**
     * Set <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p>
     * @param HostHeader <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p>
     */
    public void setHostHeader(String HostHeader) {
        this.HostHeader = HostHeader;
    }

    /**
     * Get <p>BYOK的ID，当AccessType为PrivateCustom时生效</p> 
     * @return ServiceProviderId <p>BYOK的ID，当AccessType为PrivateCustom时生效</p>
     */
    public String getServiceProviderId() {
        return this.ServiceProviderId;
    }

    /**
     * Set <p>BYOK的ID，当AccessType为PrivateCustom时生效</p>
     * @param ServiceProviderId <p>BYOK的ID，当AccessType为PrivateCustom时生效</p>
     */
    public void setServiceProviderId(String ServiceProviderId) {
        this.ServiceProviderId = ServiceProviderId;
    }

    /**
     * Get <p>是否校验服务提供商的SSL证书</p><p>默认值：AccessType取值为：</p><ul><li>PublicBYOK时，该参数无效；</li><li>PublicCustom时，该参数默认为true；</li><li>PrivateCustom时，该参数默认为false；</li></ul> 
     * @return VerifySSL <p>是否校验服务提供商的SSL证书</p><p>默认值：AccessType取值为：</p><ul><li>PublicBYOK时，该参数无效；</li><li>PublicCustom时，该参数默认为true；</li><li>PrivateCustom时，该参数默认为false；</li></ul>
     */
    public Boolean getVerifySSL() {
        return this.VerifySSL;
    }

    /**
     * Set <p>是否校验服务提供商的SSL证书</p><p>默认值：AccessType取值为：</p><ul><li>PublicBYOK时，该参数无效；</li><li>PublicCustom时，该参数默认为true；</li><li>PrivateCustom时，该参数默认为false；</li></ul>
     * @param VerifySSL <p>是否校验服务提供商的SSL证书</p><p>默认值：AccessType取值为：</p><ul><li>PublicBYOK时，该参数无效；</li><li>PublicCustom时，该参数默认为true；</li><li>PrivateCustom时，该参数默认为false；</li></ul>
     */
    public void setVerifySSL(Boolean VerifySSL) {
        this.VerifySSL = VerifySSL;
    }

    /**
     * Get <p>健康检查协议</p><p>枚举值：</p><ul><li>chat： 表示/chat/completion协议</li><li>messages： 表示/v1/messages协议</li><li>responses： 表示/responses协议</li></ul> 
     * @return HealthCheckProtocol <p>健康检查协议</p><p>枚举值：</p><ul><li>chat： 表示/chat/completion协议</li><li>messages： 表示/v1/messages协议</li><li>responses： 表示/responses协议</li></ul>
     */
    public String getHealthCheckProtocol() {
        return this.HealthCheckProtocol;
    }

    /**
     * Set <p>健康检查协议</p><p>枚举值：</p><ul><li>chat： 表示/chat/completion协议</li><li>messages： 表示/v1/messages协议</li><li>responses： 表示/responses协议</li></ul>
     * @param HealthCheckProtocol <p>健康检查协议</p><p>枚举值：</p><ul><li>chat： 表示/chat/completion协议</li><li>messages： 表示/v1/messages协议</li><li>responses： 表示/responses协议</li></ul>
     */
    public void setHealthCheckProtocol(String HealthCheckProtocol) {
        this.HealthCheckProtocol = HealthCheckProtocol;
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
     * Get <p>对应模型的能力</p><p>枚举值：</p><ul><li>chat： 生文能力</li><li>embedding： 向量能力</li><li>rerank： 重排序能力</li><li>video： 生视频能力</li><li>realtime： 实时语音能力</li></ul><p>realtime 使用 ApiBase 与 EndpointPath 单端点配置，EndpointPath 必填，不支持 HealthCheckProtocol。默认采用 Model 健康检查，也可采用 Service 方式。</p> 
     * @return Capability <p>对应模型的能力</p><p>枚举值：</p><ul><li>chat： 生文能力</li><li>embedding： 向量能力</li><li>rerank： 重排序能力</li><li>video： 生视频能力</li><li>realtime： 实时语音能力</li></ul><p>realtime 使用 ApiBase 与 EndpointPath 单端点配置，EndpointPath 必填，不支持 HealthCheckProtocol。默认采用 Model 健康检查，也可采用 Service 方式。</p>
     */
    public String getCapability() {
        return this.Capability;
    }

    /**
     * Set <p>对应模型的能力</p><p>枚举值：</p><ul><li>chat： 生文能力</li><li>embedding： 向量能力</li><li>rerank： 重排序能力</li><li>video： 生视频能力</li><li>realtime： 实时语音能力</li></ul><p>realtime 使用 ApiBase 与 EndpointPath 单端点配置，EndpointPath 必填，不支持 HealthCheckProtocol。默认采用 Model 健康检查，也可采用 Service 方式。</p>
     * @param Capability <p>对应模型的能力</p><p>枚举值：</p><ul><li>chat： 生文能力</li><li>embedding： 向量能力</li><li>rerank： 重排序能力</li><li>video： 生视频能力</li><li>realtime： 实时语音能力</li></ul><p>realtime 使用 ApiBase 与 EndpointPath 单端点配置，EndpointPath 必填，不支持 HealthCheckProtocol。默认采用 Model 健康检查，也可采用 Service 方式。</p>
     */
    public void setCapability(String Capability) {
        this.Capability = Capability;
    }

    /**
     * Get <p>端点路径</p> 
     * @return EndpointPath <p>端点路径</p>
     */
    public String getEndpointPath() {
        return this.EndpointPath;
    }

    /**
     * Set <p>端点路径</p>
     * @param EndpointPath <p>端点路径</p>
     */
    public void setEndpointPath(String EndpointPath) {
        this.EndpointPath = EndpointPath;
    }

    /**
     * Get <p>健康检查方式</p><p>枚举值：</p><ul><li>Service： 探测服务可用性</li><li>Model： 探测模型可用性</li></ul> 
     * @return HealthCheckMethod <p>健康检查方式</p><p>枚举值：</p><ul><li>Service： 探测服务可用性</li><li>Model： 探测模型可用性</li></ul>
     */
    public String getHealthCheckMethod() {
        return this.HealthCheckMethod;
    }

    /**
     * Set <p>健康检查方式</p><p>枚举值：</p><ul><li>Service： 探测服务可用性</li><li>Model： 探测模型可用性</li></ul>
     * @param HealthCheckMethod <p>健康检查方式</p><p>枚举值：</p><ul><li>Service： 探测服务可用性</li><li>Model： 探测模型可用性</li></ul>
     */
    public void setHealthCheckMethod(String HealthCheckMethod) {
        this.HealthCheckMethod = HealthCheckMethod;
    }

    /**
     * Get <p>健康检查路径。仅HealthCheckMethod为Service时生效。</p> 
     * @return HealthCheckPath <p>健康检查路径。仅HealthCheckMethod为Service时生效。</p>
     */
    public String getHealthCheckPath() {
        return this.HealthCheckPath;
    }

    /**
     * Set <p>健康检查路径。仅HealthCheckMethod为Service时生效。</p>
     * @param HealthCheckPath <p>健康检查路径。仅HealthCheckMethod为Service时生效。</p>
     */
    public void setHealthCheckPath(String HealthCheckPath) {
        this.HealthCheckPath = HealthCheckPath;
    }

    /**
     * Get <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网测试须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ProviderKey、Models及IntranetSite；文本协议通过已有HealthCheckProtocol选择，无需填写EndpointPath。Service探测路径由平台确定，无需填写HealthCheckPath。</p> 
     * @return ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网测试须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ProviderKey、Models及IntranetSite；文本协议通过已有HealthCheckProtocol选择，无需填写EndpointPath。Service探测路径由平台确定，无需填写HealthCheckPath。</p>
     */
    public String getConnectionType() {
        return this.ConnectionType;
    }

    /**
     * Set <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网测试须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ProviderKey、Models及IntranetSite；文本协议通过已有HealthCheckProtocol选择，无需填写EndpointPath。Service探测路径由平台确定，无需填写HealthCheckPath。</p>
     * @param ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务，不支持Token Plan。内网地址及文本请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网测试须提供ModelProvider=tokenhub、ModelProtocol=tokenhub、ProviderKey、Models及IntranetSite；文本协议通过已有HealthCheckProtocol选择，无需填写EndpointPath。Service探测路径由平台确定，无需填写HealthCheckPath。</p>
     */
    public void setConnectionType(String ConnectionType) {
        this.ConnectionType = ConnectionType;
    }

    /**
     * Get <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId或ProviderKeyId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p> 
     * @return IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId或ProviderKeyId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public String getIntranetSite() {
        return this.IntranetSite;
    }

    /**
     * Set <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId或ProviderKeyId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     * @param IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ServiceProviderId或ProviderKeyId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public void setIntranetSite(String IntranetSite) {
        this.IntranetSite = IntranetSite;
    }

    public TestServiceProviderConnectionRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TestServiceProviderConnectionRequest(TestServiceProviderConnectionRequest source) {
        if (source.Models != null) {
            this.Models = new String[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new String(source.Models[i]);
            }
        }
        if (source.ProviderKey != null) {
            this.ProviderKey = new String(source.ProviderKey);
        }
        if (source.ProviderKeyId != null) {
            this.ProviderKeyId = new String(source.ProviderKeyId);
        }
        if (source.AccessType != null) {
            this.AccessType = new String(source.AccessType);
        }
        if (source.ModelProvider != null) {
            this.ModelProvider = new String(source.ModelProvider);
        }
        if (source.ModelProtocol != null) {
            this.ModelProtocol = new String(source.ModelProtocol);
        }
        if (source.ApiBase != null) {
            this.ApiBase = new String(source.ApiBase);
        }
        if (source.HostHeader != null) {
            this.HostHeader = new String(source.HostHeader);
        }
        if (source.ServiceProviderId != null) {
            this.ServiceProviderId = new String(source.ServiceProviderId);
        }
        if (source.VerifySSL != null) {
            this.VerifySSL = new Boolean(source.VerifySSL);
        }
        if (source.HealthCheckProtocol != null) {
            this.HealthCheckProtocol = new String(source.HealthCheckProtocol);
        }
        if (source.CMRPrivateNetworkTunnelId != null) {
            this.CMRPrivateNetworkTunnelId = new String(source.CMRPrivateNetworkTunnelId);
        }
        if (source.Capability != null) {
            this.Capability = new String(source.Capability);
        }
        if (source.EndpointPath != null) {
            this.EndpointPath = new String(source.EndpointPath);
        }
        if (source.HealthCheckMethod != null) {
            this.HealthCheckMethod = new String(source.HealthCheckMethod);
        }
        if (source.HealthCheckPath != null) {
            this.HealthCheckPath = new String(source.HealthCheckPath);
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
        this.setParamArraySimple(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "ProviderKey", this.ProviderKey);
        this.setParamSimple(map, prefix + "ProviderKeyId", this.ProviderKeyId);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "ModelProvider", this.ModelProvider);
        this.setParamSimple(map, prefix + "ModelProtocol", this.ModelProtocol);
        this.setParamSimple(map, prefix + "ApiBase", this.ApiBase);
        this.setParamSimple(map, prefix + "HostHeader", this.HostHeader);
        this.setParamSimple(map, prefix + "ServiceProviderId", this.ServiceProviderId);
        this.setParamSimple(map, prefix + "VerifySSL", this.VerifySSL);
        this.setParamSimple(map, prefix + "HealthCheckProtocol", this.HealthCheckProtocol);
        this.setParamSimple(map, prefix + "CMRPrivateNetworkTunnelId", this.CMRPrivateNetworkTunnelId);
        this.setParamSimple(map, prefix + "Capability", this.Capability);
        this.setParamSimple(map, prefix + "EndpointPath", this.EndpointPath);
        this.setParamSimple(map, prefix + "HealthCheckMethod", this.HealthCheckMethod);
        this.setParamSimple(map, prefix + "HealthCheckPath", this.HealthCheckPath);
        this.setParamSimple(map, prefix + "ConnectionType", this.ConnectionType);
        this.setParamSimple(map, prefix + "IntranetSite", this.IntranetSite);

    }
}


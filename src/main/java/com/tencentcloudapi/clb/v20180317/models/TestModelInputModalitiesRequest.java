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

public class TestModelInputModalitiesRequest extends AbstractModel {

    /**
    * <p>待探测的模型（原始模型名称）</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>待探测的API Key（明文）</p>
    */
    @SerializedName("ProviderKey")
    @Expose
    private String ProviderKey;

    /**
    * <p>已创建的BYOK API Key ID（与ProviderKey二选一传入）</p>
    */
    @SerializedName("ProviderKeyId")
    @Expose
    private String ProviderKeyId;

    /**
    * <p>BYOK类型，当ProviderKey传入时必填</p>
    */
    @SerializedName("AccessType")
    @Expose
    private String AccessType;

    /**
    * <p>模型厂商协议，当ProviderKey传入时必填</p>
    */
    @SerializedName("ModelProtocol")
    @Expose
    private String ModelProtocol;

    /**
    * <p>模型的厂商</p>
    */
    @SerializedName("ModelProvider")
    @Expose
    private String ModelProvider;

    /**
    * <p>自定义ApiBase，当ProviderKey传入且AccessType且PrivateCustom/PublicCustom时必填</p><p>ConnectionType为IntranetAccess时省略，由平台确定内网地址，传入将被拒绝。</p>
    */
    @SerializedName("ApiBase")
    @Expose
    private String ApiBase;

    /**
    * <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
    */
    @SerializedName("HostHeader")
    @Expose
    private String HostHeader;

    /**
    * <p>BYOK实例ID，当AccessType为PrivateCustom时生效，ProviderKey传入时必填</p>
    */
    @SerializedName("ServiceProviderId")
    @Expose
    private String ServiceProviderId;

    /**
    * <p>是否校验服务提供商的SSL证书</p><p>PublicBYOK时为True且禁止传入；若传入VerifySSL，则优先同步入参逻辑；若传入了ServiceProviderId则同步已创建的Byok实例该Model的逻辑；否则PublicCustom模式下为True，PrivateCustom模式下为False。</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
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
    * <p>CMR私网管道ID</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
    */
    @SerializedName("CMRPrivateNetworkTunnelId")
    @Expose
    private String CMRPrivateNetworkTunnelId;

    /**
    * <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务的生文模型，不支持Token Plan。内网地址及请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId或ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网探测须提供AccessType=PublicCustom、ModelProvider=tokenhub、ModelProtocol（如tokenhub-chat）、ProviderKey、Model及IntranetSite。</p><p>内网接入的探测协议取实例协议，显式传入的HealthCheckProtocol必须一致。内网接入的探测结果仅随本次响应返回，不更新模型已记录的多模态能力。</p>
    */
    @SerializedName("ConnectionType")
    @Expose
    private String ConnectionType;

    /**
    * <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ProviderKeyId或ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
    */
    @SerializedName("IntranetSite")
    @Expose
    private String IntranetSite;

    /**
     * Get <p>待探测的模型（原始模型名称）</p> 
     * @return Model <p>待探测的模型（原始模型名称）</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>待探测的模型（原始模型名称）</p>
     * @param Model <p>待探测的模型（原始模型名称）</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>待探测的API Key（明文）</p> 
     * @return ProviderKey <p>待探测的API Key（明文）</p>
     */
    public String getProviderKey() {
        return this.ProviderKey;
    }

    /**
     * Set <p>待探测的API Key（明文）</p>
     * @param ProviderKey <p>待探测的API Key（明文）</p>
     */
    public void setProviderKey(String ProviderKey) {
        this.ProviderKey = ProviderKey;
    }

    /**
     * Get <p>已创建的BYOK API Key ID（与ProviderKey二选一传入）</p> 
     * @return ProviderKeyId <p>已创建的BYOK API Key ID（与ProviderKey二选一传入）</p>
     */
    public String getProviderKeyId() {
        return this.ProviderKeyId;
    }

    /**
     * Set <p>已创建的BYOK API Key ID（与ProviderKey二选一传入）</p>
     * @param ProviderKeyId <p>已创建的BYOK API Key ID（与ProviderKey二选一传入）</p>
     */
    public void setProviderKeyId(String ProviderKeyId) {
        this.ProviderKeyId = ProviderKeyId;
    }

    /**
     * Get <p>BYOK类型，当ProviderKey传入时必填</p> 
     * @return AccessType <p>BYOK类型，当ProviderKey传入时必填</p>
     */
    public String getAccessType() {
        return this.AccessType;
    }

    /**
     * Set <p>BYOK类型，当ProviderKey传入时必填</p>
     * @param AccessType <p>BYOK类型，当ProviderKey传入时必填</p>
     */
    public void setAccessType(String AccessType) {
        this.AccessType = AccessType;
    }

    /**
     * Get <p>模型厂商协议，当ProviderKey传入时必填</p> 
     * @return ModelProtocol <p>模型厂商协议，当ProviderKey传入时必填</p>
     */
    public String getModelProtocol() {
        return this.ModelProtocol;
    }

    /**
     * Set <p>模型厂商协议，当ProviderKey传入时必填</p>
     * @param ModelProtocol <p>模型厂商协议，当ProviderKey传入时必填</p>
     */
    public void setModelProtocol(String ModelProtocol) {
        this.ModelProtocol = ModelProtocol;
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
     * Get <p>自定义ApiBase，当ProviderKey传入且AccessType且PrivateCustom/PublicCustom时必填</p><p>ConnectionType为IntranetAccess时省略，由平台确定内网地址，传入将被拒绝。</p> 
     * @return ApiBase <p>自定义ApiBase，当ProviderKey传入且AccessType且PrivateCustom/PublicCustom时必填</p><p>ConnectionType为IntranetAccess时省略，由平台确定内网地址，传入将被拒绝。</p>
     */
    public String getApiBase() {
        return this.ApiBase;
    }

    /**
     * Set <p>自定义ApiBase，当ProviderKey传入且AccessType且PrivateCustom/PublicCustom时必填</p><p>ConnectionType为IntranetAccess时省略，由平台确定内网地址，传入将被拒绝。</p>
     * @param ApiBase <p>自定义ApiBase，当ProviderKey传入且AccessType且PrivateCustom/PublicCustom时必填</p><p>ConnectionType为IntranetAccess时省略，由平台确定内网地址，传入将被拒绝。</p>
     */
    public void setApiBase(String ApiBase) {
        this.ApiBase = ApiBase;
    }

    /**
     * Get <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p> 
     * @return HostHeader <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     */
    public String getHostHeader() {
        return this.HostHeader;
    }

    /**
     * Set <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     * @param HostHeader <p>请求携带的Host头部，当AccessType为PrivateCustom时生效</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     */
    public void setHostHeader(String HostHeader) {
        this.HostHeader = HostHeader;
    }

    /**
     * Get <p>BYOK实例ID，当AccessType为PrivateCustom时生效，ProviderKey传入时必填</p> 
     * @return ServiceProviderId <p>BYOK实例ID，当AccessType为PrivateCustom时生效，ProviderKey传入时必填</p>
     */
    public String getServiceProviderId() {
        return this.ServiceProviderId;
    }

    /**
     * Set <p>BYOK实例ID，当AccessType为PrivateCustom时生效，ProviderKey传入时必填</p>
     * @param ServiceProviderId <p>BYOK实例ID，当AccessType为PrivateCustom时生效，ProviderKey传入时必填</p>
     */
    public void setServiceProviderId(String ServiceProviderId) {
        this.ServiceProviderId = ServiceProviderId;
    }

    /**
     * Get <p>是否校验服务提供商的SSL证书</p><p>PublicBYOK时为True且禁止传入；若传入VerifySSL，则优先同步入参逻辑；若传入了ServiceProviderId则同步已创建的Byok实例该Model的逻辑；否则PublicCustom模式下为True，PrivateCustom模式下为False。</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p> 
     * @return VerifySSL <p>是否校验服务提供商的SSL证书</p><p>PublicBYOK时为True且禁止传入；若传入VerifySSL，则优先同步入参逻辑；若传入了ServiceProviderId则同步已创建的Byok实例该Model的逻辑；否则PublicCustom模式下为True，PrivateCustom模式下为False。</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     */
    public Boolean getVerifySSL() {
        return this.VerifySSL;
    }

    /**
     * Set <p>是否校验服务提供商的SSL证书</p><p>PublicBYOK时为True且禁止传入；若传入VerifySSL，则优先同步入参逻辑；若传入了ServiceProviderId则同步已创建的Byok实例该Model的逻辑；否则PublicCustom模式下为True，PrivateCustom模式下为False。</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     * @param VerifySSL <p>是否校验服务提供商的SSL证书</p><p>PublicBYOK时为True且禁止传入；若传入VerifySSL，则优先同步入参逻辑；若传入了ServiceProviderId则同步已创建的Byok实例该Model的逻辑；否则PublicCustom模式下为True，PrivateCustom模式下为False。</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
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
     * Get <p>CMR私网管道ID</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p> 
     * @return CMRPrivateNetworkTunnelId <p>CMR私网管道ID</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     */
    public String getCMRPrivateNetworkTunnelId() {
        return this.CMRPrivateNetworkTunnelId;
    }

    /**
     * Set <p>CMR私网管道ID</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     * @param CMRPrivateNetworkTunnelId <p>CMR私网管道ID</p><p>ConnectionType为IntranetAccess时省略，传入将被拒绝。</p>
     */
    public void setCMRPrivateNetworkTunnelId(String CMRPrivateNetworkTunnelId) {
        this.CMRPrivateNetworkTunnelId = CMRPrivateNetworkTunnelId;
    }

    /**
     * Get <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务的生文模型，不支持Token Plan。内网地址及请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId或ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网探测须提供AccessType=PublicCustom、ModelProvider=tokenhub、ModelProtocol（如tokenhub-chat）、ProviderKey、Model及IntranetSite。</p><p>内网接入的探测协议取实例协议，显式传入的HealthCheckProtocol必须一致。内网接入的探测结果仅随本次响应返回，不更新模型已记录的多模态能力。</p> 
     * @return ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务的生文模型，不支持Token Plan。内网地址及请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId或ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网探测须提供AccessType=PublicCustom、ModelProvider=tokenhub、ModelProtocol（如tokenhub-chat）、ProviderKey、Model及IntranetSite。</p><p>内网接入的探测协议取实例协议，显式传入的HealthCheckProtocol必须一致。内网接入的探测结果仅随本次响应返回，不更新模型已记录的多模态能力。</p>
     */
    public String getConnectionType() {
        return this.ConnectionType;
    }

    /**
     * Set <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务的生文模型，不支持Token Plan。内网地址及请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId或ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网探测须提供AccessType=PublicCustom、ModelProvider=tokenhub、ModelProtocol（如tokenhub-chat）、ProviderKey、Model及IntranetSite。</p><p>内网接入的探测协议取实例协议，显式传入的HealthCheckProtocol必须一致。内网接入的探测结果仅随本次响应返回，不更新模型已记录的多模态能力。</p>
     * @param ConnectionType <p>连接方式。可选值：Public（沿用原有接入方式）、IntranetAccess（内网接入 / Intranet Access）。内网接入当前仅适用于TokenHub按量服务的生文模型，不支持Token Plan。内网地址及请求路径由平台确定，不传ApiBase、HostHeader、VerifySSL或私网管道参数。</p><p>通过ProviderKeyId或ServiceProviderId读取已有接入时，不传则使用已保存的连接方式，显式传入必须与实例一致；其他情况不传默认Public。创建前内网探测须提供AccessType=PublicCustom、ModelProvider=tokenhub、ModelProtocol（如tokenhub-chat）、ProviderKey、Model及IntranetSite。</p><p>内网接入的探测协议取实例协议，显式传入的HealthCheckProtocol必须一致。内网接入的探测结果仅随本次响应返回，不更新模型已记录的多模态能力。</p>
     */
    public void setConnectionType(String ConnectionType) {
        this.ConnectionType = ConnectionType;
    }

    /**
     * Get <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ProviderKeyId或ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p> 
     * @return IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ProviderKeyId或ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public String getIntranetSite() {
        return this.IntranetSite;
    }

    /**
     * Set <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ProviderKeyId或ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     * @param IntranetSite <p>内网接入站点，标识用户选择的账号站点及地域，取值与CreateModel的IntranetSite一致。仅ConnectionType=IntranetAccess时有效；Public时不允许传入。</p><p>支持中英文输入，取值须与下列文案之一完全一致（英文 / 中文等价）：</p><ul><li>Mainland Account (Guangzhou) - Pay-as-you-go / 国内站（广州）· 按量计费：国内站账号，广州地域</li><li>Mainland Account (Singapore) - Pay-as-you-go / 国内站（新加坡）· 按量计费：国内站账号，新加坡地域</li><li>International Account (Guangzhou) - Pay-as-you-go / 国际站（广州）· 按量计费：国际站账号，广州地域</li><li>International Account (Singapore) - Pay-as-you-go / 国际站（新加坡）· 按量计费：国际站账号，新加坡地域</li></ul><p>创建前测试/查询内网时必填，服务端按该站点地域确定内网目标，不再按主账号站点及公共参数Region推断，以保证测试目标与CreateModel最终创建的目标一致。通过ProviderKeyId或ServiceProviderId读取已有内网接入时可不传，使用实例已保存的站点；显式传入必须与实例一致。取值不在上述范围内或该站点地域未配置内网目标时返回InvalidParameter。</p>
     */
    public void setIntranetSite(String IntranetSite) {
        this.IntranetSite = IntranetSite;
    }

    public TestModelInputModalitiesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TestModelInputModalitiesRequest(TestModelInputModalitiesRequest source) {
        if (source.Model != null) {
            this.Model = new String(source.Model);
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
        if (source.ModelProtocol != null) {
            this.ModelProtocol = new String(source.ModelProtocol);
        }
        if (source.ModelProvider != null) {
            this.ModelProvider = new String(source.ModelProvider);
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
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "ProviderKey", this.ProviderKey);
        this.setParamSimple(map, prefix + "ProviderKeyId", this.ProviderKeyId);
        this.setParamSimple(map, prefix + "AccessType", this.AccessType);
        this.setParamSimple(map, prefix + "ModelProtocol", this.ModelProtocol);
        this.setParamSimple(map, prefix + "ModelProvider", this.ModelProvider);
        this.setParamSimple(map, prefix + "ApiBase", this.ApiBase);
        this.setParamSimple(map, prefix + "HostHeader", this.HostHeader);
        this.setParamSimple(map, prefix + "ServiceProviderId", this.ServiceProviderId);
        this.setParamSimple(map, prefix + "VerifySSL", this.VerifySSL);
        this.setParamSimple(map, prefix + "HealthCheckProtocol", this.HealthCheckProtocol);
        this.setParamSimple(map, prefix + "CMRPrivateNetworkTunnelId", this.CMRPrivateNetworkTunnelId);
        this.setParamSimple(map, prefix + "ConnectionType", this.ConnectionType);
        this.setParamSimple(map, prefix + "IntranetSite", this.IntranetSite);

    }
}


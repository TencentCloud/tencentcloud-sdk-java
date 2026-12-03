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

public class InferenceService extends AbstractModel {

    /**
    * <p>推理服务 ID。</p>
    */
    @SerializedName("ServiceId")
    @Expose
    private String ServiceId;

    /**
    * <p>推理服务的名称。</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>描述信息。</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>模型服务监听端口。</p><p>取值范围：[1024, 9999]</p>
    */
    @SerializedName("ListenPort")
    @Expose
    private Long ListenPort;

    /**
    * <p>推理服务的请求路径列表。最多支持 20 个路径。</p>
    */
    @SerializedName("RequestPaths")
    @Expose
    private String [] RequestPaths;

    /**
    * <p>推理服务的容器配置。</p>
    */
    @SerializedName("Containers")
    @Expose
    private InferenceContainerConfig [] Containers;

    /**
    * <p>推理服务的资源配置。</p>
    */
    @SerializedName("ResourceConfig")
    @Expose
    private InferenceResourceConfig ResourceConfig;

    /**
    * <p>推理服务亲和性配置。</p>
    */
    @SerializedName("AffinityConfig")
    @Expose
    private InferenceAffinityConfig AffinityConfig;

    /**
    * <p>推理服务状态，包含以下几种状态：<li>Deploying：部署中；</li><li>Running：运行中；</li><li>Stopping：停止中；</li><li>Stopped：已停止；</li><li>Exception：异常；</li><li>Banned：被封禁。</li></p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>伸缩状态。取值有：<li>Normal：稳定运行，无进行中的伸缩操作；</li><li>ScalingOut：扩容中；</li><li>ScalingIn：缩容中。</li></p>
    */
    @SerializedName("ScalingStatus")
    @Expose
    private String ScalingStatus;

    /**
    * <p>当前运行中的实例数量。</p>
    */
    @SerializedName("CurrentInstanceCount")
    @Expose
    private Long CurrentInstanceCount;

    /**
    * <p>推理访问地址，可通过链接访问底层模型进行推理。</p>
    */
    @SerializedName("InferenceURL")
    @Expose
    private String InferenceURL;

    /**
    * <p>创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get <p>推理服务 ID。</p> 
     * @return ServiceId <p>推理服务 ID。</p>
     */
    public String getServiceId() {
        return this.ServiceId;
    }

    /**
     * Set <p>推理服务 ID。</p>
     * @param ServiceId <p>推理服务 ID。</p>
     */
    public void setServiceId(String ServiceId) {
        this.ServiceId = ServiceId;
    }

    /**
     * Get <p>推理服务的名称。</p> 
     * @return Name <p>推理服务的名称。</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>推理服务的名称。</p>
     * @param Name <p>推理服务的名称。</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>描述信息。</p> 
     * @return Description <p>描述信息。</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>描述信息。</p>
     * @param Description <p>描述信息。</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>模型服务监听端口。</p><p>取值范围：[1024, 9999]</p> 
     * @return ListenPort <p>模型服务监听端口。</p><p>取值范围：[1024, 9999]</p>
     */
    public Long getListenPort() {
        return this.ListenPort;
    }

    /**
     * Set <p>模型服务监听端口。</p><p>取值范围：[1024, 9999]</p>
     * @param ListenPort <p>模型服务监听端口。</p><p>取值范围：[1024, 9999]</p>
     */
    public void setListenPort(Long ListenPort) {
        this.ListenPort = ListenPort;
    }

    /**
     * Get <p>推理服务的请求路径列表。最多支持 20 个路径。</p> 
     * @return RequestPaths <p>推理服务的请求路径列表。最多支持 20 个路径。</p>
     */
    public String [] getRequestPaths() {
        return this.RequestPaths;
    }

    /**
     * Set <p>推理服务的请求路径列表。最多支持 20 个路径。</p>
     * @param RequestPaths <p>推理服务的请求路径列表。最多支持 20 个路径。</p>
     */
    public void setRequestPaths(String [] RequestPaths) {
        this.RequestPaths = RequestPaths;
    }

    /**
     * Get <p>推理服务的容器配置。</p> 
     * @return Containers <p>推理服务的容器配置。</p>
     */
    public InferenceContainerConfig [] getContainers() {
        return this.Containers;
    }

    /**
     * Set <p>推理服务的容器配置。</p>
     * @param Containers <p>推理服务的容器配置。</p>
     */
    public void setContainers(InferenceContainerConfig [] Containers) {
        this.Containers = Containers;
    }

    /**
     * Get <p>推理服务的资源配置。</p> 
     * @return ResourceConfig <p>推理服务的资源配置。</p>
     */
    public InferenceResourceConfig getResourceConfig() {
        return this.ResourceConfig;
    }

    /**
     * Set <p>推理服务的资源配置。</p>
     * @param ResourceConfig <p>推理服务的资源配置。</p>
     */
    public void setResourceConfig(InferenceResourceConfig ResourceConfig) {
        this.ResourceConfig = ResourceConfig;
    }

    /**
     * Get <p>推理服务亲和性配置。</p> 
     * @return AffinityConfig <p>推理服务亲和性配置。</p>
     */
    public InferenceAffinityConfig getAffinityConfig() {
        return this.AffinityConfig;
    }

    /**
     * Set <p>推理服务亲和性配置。</p>
     * @param AffinityConfig <p>推理服务亲和性配置。</p>
     */
    public void setAffinityConfig(InferenceAffinityConfig AffinityConfig) {
        this.AffinityConfig = AffinityConfig;
    }

    /**
     * Get <p>推理服务状态，包含以下几种状态：<li>Deploying：部署中；</li><li>Running：运行中；</li><li>Stopping：停止中；</li><li>Stopped：已停止；</li><li>Exception：异常；</li><li>Banned：被封禁。</li></p> 
     * @return Status <p>推理服务状态，包含以下几种状态：<li>Deploying：部署中；</li><li>Running：运行中；</li><li>Stopping：停止中；</li><li>Stopped：已停止；</li><li>Exception：异常；</li><li>Banned：被封禁。</li></p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>推理服务状态，包含以下几种状态：<li>Deploying：部署中；</li><li>Running：运行中；</li><li>Stopping：停止中；</li><li>Stopped：已停止；</li><li>Exception：异常；</li><li>Banned：被封禁。</li></p>
     * @param Status <p>推理服务状态，包含以下几种状态：<li>Deploying：部署中；</li><li>Running：运行中；</li><li>Stopping：停止中；</li><li>Stopped：已停止；</li><li>Exception：异常；</li><li>Banned：被封禁。</li></p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>伸缩状态。取值有：<li>Normal：稳定运行，无进行中的伸缩操作；</li><li>ScalingOut：扩容中；</li><li>ScalingIn：缩容中。</li></p> 
     * @return ScalingStatus <p>伸缩状态。取值有：<li>Normal：稳定运行，无进行中的伸缩操作；</li><li>ScalingOut：扩容中；</li><li>ScalingIn：缩容中。</li></p>
     */
    public String getScalingStatus() {
        return this.ScalingStatus;
    }

    /**
     * Set <p>伸缩状态。取值有：<li>Normal：稳定运行，无进行中的伸缩操作；</li><li>ScalingOut：扩容中；</li><li>ScalingIn：缩容中。</li></p>
     * @param ScalingStatus <p>伸缩状态。取值有：<li>Normal：稳定运行，无进行中的伸缩操作；</li><li>ScalingOut：扩容中；</li><li>ScalingIn：缩容中。</li></p>
     */
    public void setScalingStatus(String ScalingStatus) {
        this.ScalingStatus = ScalingStatus;
    }

    /**
     * Get <p>当前运行中的实例数量。</p> 
     * @return CurrentInstanceCount <p>当前运行中的实例数量。</p>
     */
    public Long getCurrentInstanceCount() {
        return this.CurrentInstanceCount;
    }

    /**
     * Set <p>当前运行中的实例数量。</p>
     * @param CurrentInstanceCount <p>当前运行中的实例数量。</p>
     */
    public void setCurrentInstanceCount(Long CurrentInstanceCount) {
        this.CurrentInstanceCount = CurrentInstanceCount;
    }

    /**
     * Get <p>推理访问地址，可通过链接访问底层模型进行推理。</p> 
     * @return InferenceURL <p>推理访问地址，可通过链接访问底层模型进行推理。</p>
     */
    public String getInferenceURL() {
        return this.InferenceURL;
    }

    /**
     * Set <p>推理访问地址，可通过链接访问底层模型进行推理。</p>
     * @param InferenceURL <p>推理访问地址，可通过链接访问底层模型进行推理。</p>
     */
    public void setInferenceURL(String InferenceURL) {
        this.InferenceURL = InferenceURL;
    }

    /**
     * Get <p>创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p> 
     * @return CreateTime <p>创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     * @param CreateTime <p>创建时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p> 
     * @return UpdateTime <p>最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     * @param UpdateTime <p>最后修改时间，使用 <a href="https://cloud.tencent.com/document/product/266/11732#I">ISO 日期格式</a>。</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public InferenceService() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public InferenceService(InferenceService source) {
        if (source.ServiceId != null) {
            this.ServiceId = new String(source.ServiceId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ListenPort != null) {
            this.ListenPort = new Long(source.ListenPort);
        }
        if (source.RequestPaths != null) {
            this.RequestPaths = new String[source.RequestPaths.length];
            for (int i = 0; i < source.RequestPaths.length; i++) {
                this.RequestPaths[i] = new String(source.RequestPaths[i]);
            }
        }
        if (source.Containers != null) {
            this.Containers = new InferenceContainerConfig[source.Containers.length];
            for (int i = 0; i < source.Containers.length; i++) {
                this.Containers[i] = new InferenceContainerConfig(source.Containers[i]);
            }
        }
        if (source.ResourceConfig != null) {
            this.ResourceConfig = new InferenceResourceConfig(source.ResourceConfig);
        }
        if (source.AffinityConfig != null) {
            this.AffinityConfig = new InferenceAffinityConfig(source.AffinityConfig);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.ScalingStatus != null) {
            this.ScalingStatus = new String(source.ScalingStatus);
        }
        if (source.CurrentInstanceCount != null) {
            this.CurrentInstanceCount = new Long(source.CurrentInstanceCount);
        }
        if (source.InferenceURL != null) {
            this.InferenceURL = new String(source.InferenceURL);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ServiceId", this.ServiceId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ListenPort", this.ListenPort);
        this.setParamArraySimple(map, prefix + "RequestPaths.", this.RequestPaths);
        this.setParamArrayObj(map, prefix + "Containers.", this.Containers);
        this.setParamObj(map, prefix + "ResourceConfig.", this.ResourceConfig);
        this.setParamObj(map, prefix + "AffinityConfig.", this.AffinityConfig);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "ScalingStatus", this.ScalingStatus);
        this.setParamSimple(map, prefix + "CurrentInstanceCount", this.CurrentInstanceCount);
        this.setParamSimple(map, prefix + "InferenceURL", this.InferenceURL);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}


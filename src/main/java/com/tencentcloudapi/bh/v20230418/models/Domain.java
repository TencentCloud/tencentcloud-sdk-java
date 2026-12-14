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
package com.tencentcloudapi.bh.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class Domain extends AbstractModel {

    /**
    * <p>自增id</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>网络域id</p>
    */
    @SerializedName("DomainId")
    @Expose
    private String DomainId;

    /**
    * <p>网络域名称</p>
    */
    @SerializedName("DomainName")
    @Expose
    private String DomainName;

    /**
    * <p>堡垒机id</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>ip或网段</p><p>参数格式：ip：192.168.0.1；网段 192.168.0.0/24</p>
    */
    @SerializedName("WhiteIpSet")
    @Expose
    private String [] WhiteIpSet;

    /**
    * <p>是否启用  默认 1启用 0禁用</p>
    */
    @SerializedName("Enabled")
    @Expose
    private Long Enabled;

    /**
    * <p>状态 0-已断开  1-已连接</p>
    */
    @SerializedName("Status")
    @Expose
    private Long Status;

    /**
    * <p>网络域创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>是否资源默认网络域 1-资源默认网络域 0-用户添加网络域</p>
    */
    @SerializedName("Default")
    @Expose
    private Long Default;

    /**
     * Get <p>自增id</p> 
     * @return Id <p>自增id</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>自增id</p>
     * @param Id <p>自增id</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>网络域id</p> 
     * @return DomainId <p>网络域id</p>
     */
    public String getDomainId() {
        return this.DomainId;
    }

    /**
     * Set <p>网络域id</p>
     * @param DomainId <p>网络域id</p>
     */
    public void setDomainId(String DomainId) {
        this.DomainId = DomainId;
    }

    /**
     * Get <p>网络域名称</p> 
     * @return DomainName <p>网络域名称</p>
     */
    public String getDomainName() {
        return this.DomainName;
    }

    /**
     * Set <p>网络域名称</p>
     * @param DomainName <p>网络域名称</p>
     */
    public void setDomainName(String DomainName) {
        this.DomainName = DomainName;
    }

    /**
     * Get <p>堡垒机id</p> 
     * @return ResourceId <p>堡垒机id</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>堡垒机id</p>
     * @param ResourceId <p>堡垒机id</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>ip或网段</p><p>参数格式：ip：192.168.0.1；网段 192.168.0.0/24</p> 
     * @return WhiteIpSet <p>ip或网段</p><p>参数格式：ip：192.168.0.1；网段 192.168.0.0/24</p>
     */
    public String [] getWhiteIpSet() {
        return this.WhiteIpSet;
    }

    /**
     * Set <p>ip或网段</p><p>参数格式：ip：192.168.0.1；网段 192.168.0.0/24</p>
     * @param WhiteIpSet <p>ip或网段</p><p>参数格式：ip：192.168.0.1；网段 192.168.0.0/24</p>
     */
    public void setWhiteIpSet(String [] WhiteIpSet) {
        this.WhiteIpSet = WhiteIpSet;
    }

    /**
     * Get <p>是否启用  默认 1启用 0禁用</p> 
     * @return Enabled <p>是否启用  默认 1启用 0禁用</p>
     */
    public Long getEnabled() {
        return this.Enabled;
    }

    /**
     * Set <p>是否启用  默认 1启用 0禁用</p>
     * @param Enabled <p>是否启用  默认 1启用 0禁用</p>
     */
    public void setEnabled(Long Enabled) {
        this.Enabled = Enabled;
    }

    /**
     * Get <p>状态 0-已断开  1-已连接</p> 
     * @return Status <p>状态 0-已断开  1-已连接</p>
     */
    public Long getStatus() {
        return this.Status;
    }

    /**
     * Set <p>状态 0-已断开  1-已连接</p>
     * @param Status <p>状态 0-已断开  1-已连接</p>
     */
    public void setStatus(Long Status) {
        this.Status = Status;
    }

    /**
     * Get <p>网络域创建时间</p> 
     * @return CreateTime <p>网络域创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>网络域创建时间</p>
     * @param CreateTime <p>网络域创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>是否资源默认网络域 1-资源默认网络域 0-用户添加网络域</p> 
     * @return Default <p>是否资源默认网络域 1-资源默认网络域 0-用户添加网络域</p>
     */
    public Long getDefault() {
        return this.Default;
    }

    /**
     * Set <p>是否资源默认网络域 1-资源默认网络域 0-用户添加网络域</p>
     * @param Default <p>是否资源默认网络域 1-资源默认网络域 0-用户添加网络域</p>
     */
    public void setDefault(Long Default) {
        this.Default = Default;
    }

    public Domain() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Domain(Domain source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.DomainId != null) {
            this.DomainId = new String(source.DomainId);
        }
        if (source.DomainName != null) {
            this.DomainName = new String(source.DomainName);
        }
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.WhiteIpSet != null) {
            this.WhiteIpSet = new String[source.WhiteIpSet.length];
            for (int i = 0; i < source.WhiteIpSet.length; i++) {
                this.WhiteIpSet[i] = new String(source.WhiteIpSet[i]);
            }
        }
        if (source.Enabled != null) {
            this.Enabled = new Long(source.Enabled);
        }
        if (source.Status != null) {
            this.Status = new Long(source.Status);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Default != null) {
            this.Default = new Long(source.Default);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "DomainId", this.DomainId);
        this.setParamSimple(map, prefix + "DomainName", this.DomainName);
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamArraySimple(map, prefix + "WhiteIpSet.", this.WhiteIpSet);
        this.setParamSimple(map, prefix + "Enabled", this.Enabled);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Default", this.Default);

    }
}


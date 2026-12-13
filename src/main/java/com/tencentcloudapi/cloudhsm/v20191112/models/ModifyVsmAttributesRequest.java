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
package com.tencentcloudapi.cloudhsm.v20191112.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyVsmAttributesRequest extends AbstractModel {

    /**
    * <p>资源Id</p>
    */
    @SerializedName("ResourceId")
    @Expose
    private String ResourceId;

    /**
    * <p>UpdateResourceName-修改资源名称,<br>UpdateSgIds-修改安全组名称,<br>UpdateNetWork-修改网络,<br>Default-默认不修改</p>
    */
    @SerializedName("Type")
    @Expose
    private String [] Type;

    /**
    * <p>资源名称</p>
    */
    @SerializedName("ResourceName")
    @Expose
    private String ResourceName;

    /**
    * <p>安全组Id，可通过查询安全组列表接口或安全组控制台获取。</p>
    */
    @SerializedName("SgIds")
    @Expose
    private String [] SgIds;

    /**
    * <p>VpcId，可通过查询私有网络列表接口获取或在VPC控制台查看。</p>
    */
    @SerializedName("VpcId")
    @Expose
    private String VpcId;

    /**
    * <p>子网Id，通过查询子网列表接口获取或在子网控制台查看。</p>
    */
    @SerializedName("SubnetId")
    @Expose
    private String SubnetId;

    /**
    * <p>告警开关，0表示关闭告警，1表示启用告警</p>
    */
    @SerializedName("AlarmStatus")
    @Expose
    private Long AlarmStatus;

    /**
     * Get <p>资源Id</p> 
     * @return ResourceId <p>资源Id</p>
     */
    public String getResourceId() {
        return this.ResourceId;
    }

    /**
     * Set <p>资源Id</p>
     * @param ResourceId <p>资源Id</p>
     */
    public void setResourceId(String ResourceId) {
        this.ResourceId = ResourceId;
    }

    /**
     * Get <p>UpdateResourceName-修改资源名称,<br>UpdateSgIds-修改安全组名称,<br>UpdateNetWork-修改网络,<br>Default-默认不修改</p> 
     * @return Type <p>UpdateResourceName-修改资源名称,<br>UpdateSgIds-修改安全组名称,<br>UpdateNetWork-修改网络,<br>Default-默认不修改</p>
     */
    public String [] getType() {
        return this.Type;
    }

    /**
     * Set <p>UpdateResourceName-修改资源名称,<br>UpdateSgIds-修改安全组名称,<br>UpdateNetWork-修改网络,<br>Default-默认不修改</p>
     * @param Type <p>UpdateResourceName-修改资源名称,<br>UpdateSgIds-修改安全组名称,<br>UpdateNetWork-修改网络,<br>Default-默认不修改</p>
     */
    public void setType(String [] Type) {
        this.Type = Type;
    }

    /**
     * Get <p>资源名称</p> 
     * @return ResourceName <p>资源名称</p>
     */
    public String getResourceName() {
        return this.ResourceName;
    }

    /**
     * Set <p>资源名称</p>
     * @param ResourceName <p>资源名称</p>
     */
    public void setResourceName(String ResourceName) {
        this.ResourceName = ResourceName;
    }

    /**
     * Get <p>安全组Id，可通过查询安全组列表接口或安全组控制台获取。</p> 
     * @return SgIds <p>安全组Id，可通过查询安全组列表接口或安全组控制台获取。</p>
     */
    public String [] getSgIds() {
        return this.SgIds;
    }

    /**
     * Set <p>安全组Id，可通过查询安全组列表接口或安全组控制台获取。</p>
     * @param SgIds <p>安全组Id，可通过查询安全组列表接口或安全组控制台获取。</p>
     */
    public void setSgIds(String [] SgIds) {
        this.SgIds = SgIds;
    }

    /**
     * Get <p>VpcId，可通过查询私有网络列表接口获取或在VPC控制台查看。</p> 
     * @return VpcId <p>VpcId，可通过查询私有网络列表接口获取或在VPC控制台查看。</p>
     */
    public String getVpcId() {
        return this.VpcId;
    }

    /**
     * Set <p>VpcId，可通过查询私有网络列表接口获取或在VPC控制台查看。</p>
     * @param VpcId <p>VpcId，可通过查询私有网络列表接口获取或在VPC控制台查看。</p>
     */
    public void setVpcId(String VpcId) {
        this.VpcId = VpcId;
    }

    /**
     * Get <p>子网Id，通过查询子网列表接口获取或在子网控制台查看。</p> 
     * @return SubnetId <p>子网Id，通过查询子网列表接口获取或在子网控制台查看。</p>
     */
    public String getSubnetId() {
        return this.SubnetId;
    }

    /**
     * Set <p>子网Id，通过查询子网列表接口获取或在子网控制台查看。</p>
     * @param SubnetId <p>子网Id，通过查询子网列表接口获取或在子网控制台查看。</p>
     */
    public void setSubnetId(String SubnetId) {
        this.SubnetId = SubnetId;
    }

    /**
     * Get <p>告警开关，0表示关闭告警，1表示启用告警</p> 
     * @return AlarmStatus <p>告警开关，0表示关闭告警，1表示启用告警</p>
     */
    public Long getAlarmStatus() {
        return this.AlarmStatus;
    }

    /**
     * Set <p>告警开关，0表示关闭告警，1表示启用告警</p>
     * @param AlarmStatus <p>告警开关，0表示关闭告警，1表示启用告警</p>
     */
    public void setAlarmStatus(Long AlarmStatus) {
        this.AlarmStatus = AlarmStatus;
    }

    public ModifyVsmAttributesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyVsmAttributesRequest(ModifyVsmAttributesRequest source) {
        if (source.ResourceId != null) {
            this.ResourceId = new String(source.ResourceId);
        }
        if (source.Type != null) {
            this.Type = new String[source.Type.length];
            for (int i = 0; i < source.Type.length; i++) {
                this.Type[i] = new String(source.Type[i]);
            }
        }
        if (source.ResourceName != null) {
            this.ResourceName = new String(source.ResourceName);
        }
        if (source.SgIds != null) {
            this.SgIds = new String[source.SgIds.length];
            for (int i = 0; i < source.SgIds.length; i++) {
                this.SgIds[i] = new String(source.SgIds[i]);
            }
        }
        if (source.VpcId != null) {
            this.VpcId = new String(source.VpcId);
        }
        if (source.SubnetId != null) {
            this.SubnetId = new String(source.SubnetId);
        }
        if (source.AlarmStatus != null) {
            this.AlarmStatus = new Long(source.AlarmStatus);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ResourceId", this.ResourceId);
        this.setParamArraySimple(map, prefix + "Type.", this.Type);
        this.setParamSimple(map, prefix + "ResourceName", this.ResourceName);
        this.setParamArraySimple(map, prefix + "SgIds.", this.SgIds);
        this.setParamSimple(map, prefix + "VpcId", this.VpcId);
        this.setParamSimple(map, prefix + "SubnetId", this.SubnetId);
        this.setParamSimple(map, prefix + "AlarmStatus", this.AlarmStatus);

    }
}


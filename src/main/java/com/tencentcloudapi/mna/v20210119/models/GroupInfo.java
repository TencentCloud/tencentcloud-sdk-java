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
package com.tencentcloudapi.mna.v20210119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class GroupInfo extends AbstractModel {

    /**
    * <p>分组ID</p>
    */
    @SerializedName("GroupId")
    @Expose
    private String GroupId;

    /**
    * <p>分组名</p>
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * <p>分组创建的时间，单位：ms</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>分组更新的时间，单位：ms</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>分组描述</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>分组中的设备数量</p>
    */
    @SerializedName("DeviceNum")
    @Expose
    private Long DeviceNum;

    /**
    * <p>分组是否已配置可接入集群。</p><p>枚举值：</p><ul><li>0： 未配置</li><li>1： 已配置</li></ul><p>「未配置」与「已配置为空」两种状态下 AllowedClusterIds 均为空列表，需以本字段区分</p>
    */
    @SerializedName("AccessClustersConfigured")
    @Expose
    private Long AccessClustersConfigured;

    /**
    * <p>分组配置的可接入自有网关集群 ID 列表；未配置或已配置为空均返回空列表</p>
    */
    @SerializedName("AllowedClusterIds")
    @Expose
    private String [] AllowedClusterIds;

    /**
     * Get <p>分组ID</p> 
     * @return GroupId <p>分组ID</p>
     */
    public String getGroupId() {
        return this.GroupId;
    }

    /**
     * Set <p>分组ID</p>
     * @param GroupId <p>分组ID</p>
     */
    public void setGroupId(String GroupId) {
        this.GroupId = GroupId;
    }

    /**
     * Get <p>分组名</p> 
     * @return GroupName <p>分组名</p>
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set <p>分组名</p>
     * @param GroupName <p>分组名</p>
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get <p>分组创建的时间，单位：ms</p> 
     * @return CreateTime <p>分组创建的时间，单位：ms</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>分组创建的时间，单位：ms</p>
     * @param CreateTime <p>分组创建的时间，单位：ms</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>分组更新的时间，单位：ms</p> 
     * @return UpdateTime <p>分组更新的时间，单位：ms</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>分组更新的时间，单位：ms</p>
     * @param UpdateTime <p>分组更新的时间，单位：ms</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>分组描述</p> 
     * @return Description <p>分组描述</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>分组描述</p>
     * @param Description <p>分组描述</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>分组中的设备数量</p> 
     * @return DeviceNum <p>分组中的设备数量</p>
     */
    public Long getDeviceNum() {
        return this.DeviceNum;
    }

    /**
     * Set <p>分组中的设备数量</p>
     * @param DeviceNum <p>分组中的设备数量</p>
     */
    public void setDeviceNum(Long DeviceNum) {
        this.DeviceNum = DeviceNum;
    }

    /**
     * Get <p>分组是否已配置可接入集群。</p><p>枚举值：</p><ul><li>0： 未配置</li><li>1： 已配置</li></ul><p>「未配置」与「已配置为空」两种状态下 AllowedClusterIds 均为空列表，需以本字段区分</p> 
     * @return AccessClustersConfigured <p>分组是否已配置可接入集群。</p><p>枚举值：</p><ul><li>0： 未配置</li><li>1： 已配置</li></ul><p>「未配置」与「已配置为空」两种状态下 AllowedClusterIds 均为空列表，需以本字段区分</p>
     */
    public Long getAccessClustersConfigured() {
        return this.AccessClustersConfigured;
    }

    /**
     * Set <p>分组是否已配置可接入集群。</p><p>枚举值：</p><ul><li>0： 未配置</li><li>1： 已配置</li></ul><p>「未配置」与「已配置为空」两种状态下 AllowedClusterIds 均为空列表，需以本字段区分</p>
     * @param AccessClustersConfigured <p>分组是否已配置可接入集群。</p><p>枚举值：</p><ul><li>0： 未配置</li><li>1： 已配置</li></ul><p>「未配置」与「已配置为空」两种状态下 AllowedClusterIds 均为空列表，需以本字段区分</p>
     */
    public void setAccessClustersConfigured(Long AccessClustersConfigured) {
        this.AccessClustersConfigured = AccessClustersConfigured;
    }

    /**
     * Get <p>分组配置的可接入自有网关集群 ID 列表；未配置或已配置为空均返回空列表</p> 
     * @return AllowedClusterIds <p>分组配置的可接入自有网关集群 ID 列表；未配置或已配置为空均返回空列表</p>
     */
    public String [] getAllowedClusterIds() {
        return this.AllowedClusterIds;
    }

    /**
     * Set <p>分组配置的可接入自有网关集群 ID 列表；未配置或已配置为空均返回空列表</p>
     * @param AllowedClusterIds <p>分组配置的可接入自有网关集群 ID 列表；未配置或已配置为空均返回空列表</p>
     */
    public void setAllowedClusterIds(String [] AllowedClusterIds) {
        this.AllowedClusterIds = AllowedClusterIds;
    }

    public GroupInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public GroupInfo(GroupInfo source) {
        if (source.GroupId != null) {
            this.GroupId = new String(source.GroupId);
        }
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.DeviceNum != null) {
            this.DeviceNum = new Long(source.DeviceNum);
        }
        if (source.AccessClustersConfigured != null) {
            this.AccessClustersConfigured = new Long(source.AccessClustersConfigured);
        }
        if (source.AllowedClusterIds != null) {
            this.AllowedClusterIds = new String[source.AllowedClusterIds.length];
            for (int i = 0; i < source.AllowedClusterIds.length; i++) {
                this.AllowedClusterIds[i] = new String(source.AllowedClusterIds[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GroupId", this.GroupId);
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "DeviceNum", this.DeviceNum);
        this.setParamSimple(map, prefix + "AccessClustersConfigured", this.AccessClustersConfigured);
        this.setParamArraySimple(map, prefix + "AllowedClusterIds.", this.AllowedClusterIds);

    }
}


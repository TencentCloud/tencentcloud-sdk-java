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
package com.tencentcloudapi.trro.v20220325.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModifyPolicyRequest extends AbstractModel {

    /**
    * <p>修改权限配置的项目ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>修改权限配置的远端设备ID</p>
    */
    @SerializedName("RemoteDeviceId")
    @Expose
    private String RemoteDeviceId;

    /**
    * <p>权限修改涉及的现场设备ID数组</p>
    */
    @SerializedName("FieldDeviceIds")
    @Expose
    private String [] FieldDeviceIds;

    /**
    * <p>修改的目标权限模式，black为黑名单，white为白名单</p>
    */
    @SerializedName("PolicyMode")
    @Expose
    private String PolicyMode;

    /**
    * <p>修改模式</p><p>枚举值：</p><ul><li>add： 新增（添加现场设备关联）</li><li>remove： 删除（解除现场设备关联）</li><li>set： 更新（更新现场设备关联）</li></ul>
    */
    @SerializedName("ModifyMode")
    @Expose
    private String ModifyMode;

    /**
     * Get <p>修改权限配置的项目ID</p> 
     * @return ProjectId <p>修改权限配置的项目ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>修改权限配置的项目ID</p>
     * @param ProjectId <p>修改权限配置的项目ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>修改权限配置的远端设备ID</p> 
     * @return RemoteDeviceId <p>修改权限配置的远端设备ID</p>
     */
    public String getRemoteDeviceId() {
        return this.RemoteDeviceId;
    }

    /**
     * Set <p>修改权限配置的远端设备ID</p>
     * @param RemoteDeviceId <p>修改权限配置的远端设备ID</p>
     */
    public void setRemoteDeviceId(String RemoteDeviceId) {
        this.RemoteDeviceId = RemoteDeviceId;
    }

    /**
     * Get <p>权限修改涉及的现场设备ID数组</p> 
     * @return FieldDeviceIds <p>权限修改涉及的现场设备ID数组</p>
     */
    public String [] getFieldDeviceIds() {
        return this.FieldDeviceIds;
    }

    /**
     * Set <p>权限修改涉及的现场设备ID数组</p>
     * @param FieldDeviceIds <p>权限修改涉及的现场设备ID数组</p>
     */
    public void setFieldDeviceIds(String [] FieldDeviceIds) {
        this.FieldDeviceIds = FieldDeviceIds;
    }

    /**
     * Get <p>修改的目标权限模式，black为黑名单，white为白名单</p> 
     * @return PolicyMode <p>修改的目标权限模式，black为黑名单，white为白名单</p>
     */
    public String getPolicyMode() {
        return this.PolicyMode;
    }

    /**
     * Set <p>修改的目标权限模式，black为黑名单，white为白名单</p>
     * @param PolicyMode <p>修改的目标权限模式，black为黑名单，white为白名单</p>
     */
    public void setPolicyMode(String PolicyMode) {
        this.PolicyMode = PolicyMode;
    }

    /**
     * Get <p>修改模式</p><p>枚举值：</p><ul><li>add： 新增（添加现场设备关联）</li><li>remove： 删除（解除现场设备关联）</li><li>set： 更新（更新现场设备关联）</li></ul> 
     * @return ModifyMode <p>修改模式</p><p>枚举值：</p><ul><li>add： 新增（添加现场设备关联）</li><li>remove： 删除（解除现场设备关联）</li><li>set： 更新（更新现场设备关联）</li></ul>
     */
    public String getModifyMode() {
        return this.ModifyMode;
    }

    /**
     * Set <p>修改模式</p><p>枚举值：</p><ul><li>add： 新增（添加现场设备关联）</li><li>remove： 删除（解除现场设备关联）</li><li>set： 更新（更新现场设备关联）</li></ul>
     * @param ModifyMode <p>修改模式</p><p>枚举值：</p><ul><li>add： 新增（添加现场设备关联）</li><li>remove： 删除（解除现场设备关联）</li><li>set： 更新（更新现场设备关联）</li></ul>
     */
    public void setModifyMode(String ModifyMode) {
        this.ModifyMode = ModifyMode;
    }

    public ModifyPolicyRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyPolicyRequest(ModifyPolicyRequest source) {
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.RemoteDeviceId != null) {
            this.RemoteDeviceId = new String(source.RemoteDeviceId);
        }
        if (source.FieldDeviceIds != null) {
            this.FieldDeviceIds = new String[source.FieldDeviceIds.length];
            for (int i = 0; i < source.FieldDeviceIds.length; i++) {
                this.FieldDeviceIds[i] = new String(source.FieldDeviceIds[i]);
            }
        }
        if (source.PolicyMode != null) {
            this.PolicyMode = new String(source.PolicyMode);
        }
        if (source.ModifyMode != null) {
            this.ModifyMode = new String(source.ModifyMode);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "RemoteDeviceId", this.RemoteDeviceId);
        this.setParamArraySimple(map, prefix + "FieldDeviceIds.", this.FieldDeviceIds);
        this.setParamSimple(map, prefix + "PolicyMode", this.PolicyMode);
        this.setParamSimple(map, prefix + "ModifyMode", this.ModifyMode);

    }
}


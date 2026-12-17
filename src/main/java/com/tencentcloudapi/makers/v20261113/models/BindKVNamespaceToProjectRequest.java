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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class BindKVNamespaceToProjectRequest extends AbstractModel {

    /**
    * <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
    */
    @SerializedName("NamespaceId")
    @Expose
    private String NamespaceId;

    /**
    * <p>同一站点下的项目 ID，至少包含一个非空白字符</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>绑定变量名，1–63 位字母、数字或下划线，不能以数字开头；精确名称 MAKERS_KV_CACHE 为缓存保留名（区分大小写）</p>
    */
    @SerializedName("VarName")
    @Expose
    private String VarName;

    /**
     * Get <p>站点 ID，须显式指定，至少包含一个非空白字符</p> 
     * @return ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     * @param ZoneId <p>站点 ID，须显式指定，至少包含一个非空白字符</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p> 
     * @return NamespaceId <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     */
    public String getNamespaceId() {
        return this.NamespaceId;
    }

    /**
     * Set <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     * @param NamespaceId <p>该站点下的 KV 命名空间 ID，至少包含一个非空白字符</p>
     */
    public void setNamespaceId(String NamespaceId) {
        this.NamespaceId = NamespaceId;
    }

    /**
     * Get <p>同一站点下的项目 ID，至少包含一个非空白字符</p> 
     * @return ProjectId <p>同一站点下的项目 ID，至少包含一个非空白字符</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>同一站点下的项目 ID，至少包含一个非空白字符</p>
     * @param ProjectId <p>同一站点下的项目 ID，至少包含一个非空白字符</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>绑定变量名，1–63 位字母、数字或下划线，不能以数字开头；精确名称 MAKERS_KV_CACHE 为缓存保留名（区分大小写）</p> 
     * @return VarName <p>绑定变量名，1–63 位字母、数字或下划线，不能以数字开头；精确名称 MAKERS_KV_CACHE 为缓存保留名（区分大小写）</p>
     */
    public String getVarName() {
        return this.VarName;
    }

    /**
     * Set <p>绑定变量名，1–63 位字母、数字或下划线，不能以数字开头；精确名称 MAKERS_KV_CACHE 为缓存保留名（区分大小写）</p>
     * @param VarName <p>绑定变量名，1–63 位字母、数字或下划线，不能以数字开头；精确名称 MAKERS_KV_CACHE 为缓存保留名（区分大小写）</p>
     */
    public void setVarName(String VarName) {
        this.VarName = VarName;
    }

    public BindKVNamespaceToProjectRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindKVNamespaceToProjectRequest(BindKVNamespaceToProjectRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.NamespaceId != null) {
            this.NamespaceId = new String(source.NamespaceId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.VarName != null) {
            this.VarName = new String(source.VarName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "NamespaceId", this.NamespaceId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "VarName", this.VarName);

    }
}


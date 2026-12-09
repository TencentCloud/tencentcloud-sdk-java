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

public class CreateDatabaseRequest extends AbstractModel {

    /**
    * <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>库名 1–31 字符，小写字母开头，仅含小写字母、数字或下划线，不允许保留字。</p><p>数据库名称。最长 31，^[a-z][a-z0-9_]{0,30}$，且不能是保留字</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>数据库地域：ap-guangzhou 或 ap-singapore。不能用公共参数 Region 替代。</p><p>库所在地域。ap-guangzhou、ap-singapore</p>
    */
    @SerializedName("DatabaseRegion")
    @Expose
    private String DatabaseRegion;

    /**
    * <p>要绑定的项目 ID。省略则不绑定。</p><p>项目 ID。缺省不绑定；传入则库 READY 后绑定，别名缺省为 Name</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>绑定别名，只在指定 ProjectId 时生效；默认为 Name，同一项目内唯一。</p><p>只在同时传入 ProjectId 时生效。缺省为 Name。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

    /**
    * <p>展示名，最长 128，默认等于 Name。</p><p>展示名。最长 128，默认等于 Name</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
     * Get <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p> 
     * @return ZoneId <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     * @param ZoneId <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>库名 1–31 字符，小写字母开头，仅含小写字母、数字或下划线，不允许保留字。</p><p>数据库名称。最长 31，^[a-z][a-z0-9_]{0,30}$，且不能是保留字</p> 
     * @return Name <p>库名 1–31 字符，小写字母开头，仅含小写字母、数字或下划线，不允许保留字。</p><p>数据库名称。最长 31，^[a-z][a-z0-9_]{0,30}$，且不能是保留字</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>库名 1–31 字符，小写字母开头，仅含小写字母、数字或下划线，不允许保留字。</p><p>数据库名称。最长 31，^[a-z][a-z0-9_]{0,30}$，且不能是保留字</p>
     * @param Name <p>库名 1–31 字符，小写字母开头，仅含小写字母、数字或下划线，不允许保留字。</p><p>数据库名称。最长 31，^[a-z][a-z0-9_]{0,30}$，且不能是保留字</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>数据库地域：ap-guangzhou 或 ap-singapore。不能用公共参数 Region 替代。</p><p>库所在地域。ap-guangzhou、ap-singapore</p> 
     * @return DatabaseRegion <p>数据库地域：ap-guangzhou 或 ap-singapore。不能用公共参数 Region 替代。</p><p>库所在地域。ap-guangzhou、ap-singapore</p>
     */
    public String getDatabaseRegion() {
        return this.DatabaseRegion;
    }

    /**
     * Set <p>数据库地域：ap-guangzhou 或 ap-singapore。不能用公共参数 Region 替代。</p><p>库所在地域。ap-guangzhou、ap-singapore</p>
     * @param DatabaseRegion <p>数据库地域：ap-guangzhou 或 ap-singapore。不能用公共参数 Region 替代。</p><p>库所在地域。ap-guangzhou、ap-singapore</p>
     */
    public void setDatabaseRegion(String DatabaseRegion) {
        this.DatabaseRegion = DatabaseRegion;
    }

    /**
     * Get <p>要绑定的项目 ID。省略则不绑定。</p><p>项目 ID。缺省不绑定；传入则库 READY 后绑定，别名缺省为 Name</p> 
     * @return ProjectId <p>要绑定的项目 ID。省略则不绑定。</p><p>项目 ID。缺省不绑定；传入则库 READY 后绑定，别名缺省为 Name</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>要绑定的项目 ID。省略则不绑定。</p><p>项目 ID。缺省不绑定；传入则库 READY 后绑定，别名缺省为 Name</p>
     * @param ProjectId <p>要绑定的项目 ID。省略则不绑定。</p><p>项目 ID。缺省不绑定；传入则库 READY 后绑定，别名缺省为 Name</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>绑定别名，只在指定 ProjectId 时生效；默认为 Name，同一项目内唯一。</p><p>只在同时传入 ProjectId 时生效。缺省为 Name。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p> 
     * @return Alias <p>绑定别名，只在指定 ProjectId 时生效；默认为 Name，同一项目内唯一。</p><p>只在同时传入 ProjectId 时生效。缺省为 Name。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>绑定别名，只在指定 ProjectId 时生效；默认为 Name，同一项目内唯一。</p><p>只在同时传入 ProjectId 时生效。缺省为 Name。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     * @param Alias <p>绑定别名，只在指定 ProjectId 时生效；默认为 Name，同一项目内唯一。</p><p>只在同时传入 ProjectId 时生效。缺省为 Name。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    /**
     * Get <p>展示名，最长 128，默认等于 Name。</p><p>展示名。最长 128，默认等于 Name</p> 
     * @return DisplayName <p>展示名，最长 128，默认等于 Name。</p><p>展示名。最长 128，默认等于 Name</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>展示名，最长 128，默认等于 Name。</p><p>展示名。最长 128，默认等于 Name</p>
     * @param DisplayName <p>展示名，最长 128，默认等于 Name。</p><p>展示名。最长 128，默认等于 Name</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    public CreateDatabaseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateDatabaseRequest(CreateDatabaseRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.DatabaseRegion != null) {
            this.DatabaseRegion = new String(source.DatabaseRegion);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "DatabaseRegion", this.DatabaseRegion);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);

    }
}


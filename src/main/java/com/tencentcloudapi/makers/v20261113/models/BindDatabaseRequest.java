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

public class BindDatabaseRequest extends AbstractModel {

    /**
    * <p>工作空间 ID，必须属于当前账号。</p><p>Makers 站点 ID。站点守卫用来确认站点属于当前账号</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。只有 READY 可以绑</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>项目 ID。</p><p>项目 ID。与库须在同一站点</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>环境变量前缀，以字母开头，仅含字母、数字和下划线，最长 63 个字符；同一项目内唯一。 默认为 MY_PG。</p><p>环境变量前缀，默认 MY_PG。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
    */
    @SerializedName("Alias")
    @Expose
    private String Alias;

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
     * Get <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。只有 READY 可以绑</p> 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。只有 READY 可以绑</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。只有 READY 可以绑</p>
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID，数据库必须处于 READY 状态。</p><p>库 ID。只有 READY 可以绑</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>项目 ID。</p><p>项目 ID。与库须在同一站点</p> 
     * @return ProjectId <p>项目 ID。</p><p>项目 ID。与库须在同一站点</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID。</p><p>项目 ID。与库须在同一站点</p>
     * @param ProjectId <p>项目 ID。</p><p>项目 ID。与库须在同一站点</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>环境变量前缀，以字母开头，仅含字母、数字和下划线，最长 63 个字符；同一项目内唯一。 默认为 MY_PG。</p><p>环境变量前缀，默认 MY_PG。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p> 
     * @return Alias <p>环境变量前缀，以字母开头，仅含字母、数字和下划线，最长 63 个字符；同一项目内唯一。 默认为 MY_PG。</p><p>环境变量前缀，默认 MY_PG。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     */
    public String getAlias() {
        return this.Alias;
    }

    /**
     * Set <p>环境变量前缀，以字母开头，仅含字母、数字和下划线，最长 63 个字符；同一项目内唯一。 默认为 MY_PG。</p><p>环境变量前缀，默认 MY_PG。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     * @param Alias <p>环境变量前缀，以字母开头，仅含字母、数字和下划线，最长 63 个字符；同一项目内唯一。 默认为 MY_PG。</p><p>环境变量前缀，默认 MY_PG。^[A-Za-z][A-Za-z0-9_]{0,62}$，同一项目内唯一</p>
     */
    public void setAlias(String Alias) {
        this.Alias = Alias;
    }

    public BindDatabaseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BindDatabaseRequest(BindDatabaseRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Alias != null) {
            this.Alias = new String(source.Alias);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Alias", this.Alias);

    }
}


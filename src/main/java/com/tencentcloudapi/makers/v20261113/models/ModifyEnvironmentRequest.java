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

public class ModifyEnvironmentRequest extends AbstractModel {

    /**
    * <p>Makers 站点 ID</p>
    */
    @SerializedName("ZoneId")
    @Expose
    private String ZoneId;

    /**
    * <p>项目 ID</p>
    */
    @SerializedName("ProjectId")
    @Expose
    private String ProjectId;

    /**
    * <p>要修改的环境标识（不区分大小写），内置环境为 Production、Preview</p>
    */
    @SerializedName("Slug")
    @Expose
    private String Slug;

    /**
    * <p>环境名称，2~32 个字符；内置环境不允许修改</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>关联的 Git 分支规则列表，支持 glob 通配符，单条最长 255 个字符；传入即整体替换，不能与项目内其他环境重叠</p>
    */
    @SerializedName("Branches")
    @Expose
    private String [] Branches;

    /**
    * <p>推送关联分支时是否自动部署；对 Production 环境不生效</p>
    */
    @SerializedName("AutoDeploy")
    @Expose
    private Boolean AutoDeploy;

    /**
    * <p>环境专属环境变量。不传则保持不变；传入（包括空数组）则全量替换：未出现在列表中的变量会被删除，新 Key 会新增</p>
    */
    @SerializedName("EnvVars")
    @Expose
    private EnvironmentVariableInput [] EnvVars;

    /**
     * Get <p>Makers 站点 ID</p> 
     * @return ZoneId <p>Makers 站点 ID</p>
     */
    public String getZoneId() {
        return this.ZoneId;
    }

    /**
     * Set <p>Makers 站点 ID</p>
     * @param ZoneId <p>Makers 站点 ID</p>
     */
    public void setZoneId(String ZoneId) {
        this.ZoneId = ZoneId;
    }

    /**
     * Get <p>项目 ID</p> 
     * @return ProjectId <p>项目 ID</p>
     */
    public String getProjectId() {
        return this.ProjectId;
    }

    /**
     * Set <p>项目 ID</p>
     * @param ProjectId <p>项目 ID</p>
     */
    public void setProjectId(String ProjectId) {
        this.ProjectId = ProjectId;
    }

    /**
     * Get <p>要修改的环境标识（不区分大小写），内置环境为 Production、Preview</p> 
     * @return Slug <p>要修改的环境标识（不区分大小写），内置环境为 Production、Preview</p>
     */
    public String getSlug() {
        return this.Slug;
    }

    /**
     * Set <p>要修改的环境标识（不区分大小写），内置环境为 Production、Preview</p>
     * @param Slug <p>要修改的环境标识（不区分大小写），内置环境为 Production、Preview</p>
     */
    public void setSlug(String Slug) {
        this.Slug = Slug;
    }

    /**
     * Get <p>环境名称，2~32 个字符；内置环境不允许修改</p> 
     * @return Name <p>环境名称，2~32 个字符；内置环境不允许修改</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>环境名称，2~32 个字符；内置环境不允许修改</p>
     * @param Name <p>环境名称，2~32 个字符；内置环境不允许修改</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>关联的 Git 分支规则列表，支持 glob 通配符，单条最长 255 个字符；传入即整体替换，不能与项目内其他环境重叠</p> 
     * @return Branches <p>关联的 Git 分支规则列表，支持 glob 通配符，单条最长 255 个字符；传入即整体替换，不能与项目内其他环境重叠</p>
     */
    public String [] getBranches() {
        return this.Branches;
    }

    /**
     * Set <p>关联的 Git 分支规则列表，支持 glob 通配符，单条最长 255 个字符；传入即整体替换，不能与项目内其他环境重叠</p>
     * @param Branches <p>关联的 Git 分支规则列表，支持 glob 通配符，单条最长 255 个字符；传入即整体替换，不能与项目内其他环境重叠</p>
     */
    public void setBranches(String [] Branches) {
        this.Branches = Branches;
    }

    /**
     * Get <p>推送关联分支时是否自动部署；对 Production 环境不生效</p> 
     * @return AutoDeploy <p>推送关联分支时是否自动部署；对 Production 环境不生效</p>
     */
    public Boolean getAutoDeploy() {
        return this.AutoDeploy;
    }

    /**
     * Set <p>推送关联分支时是否自动部署；对 Production 环境不生效</p>
     * @param AutoDeploy <p>推送关联分支时是否自动部署；对 Production 环境不生效</p>
     */
    public void setAutoDeploy(Boolean AutoDeploy) {
        this.AutoDeploy = AutoDeploy;
    }

    /**
     * Get <p>环境专属环境变量。不传则保持不变；传入（包括空数组）则全量替换：未出现在列表中的变量会被删除，新 Key 会新增</p> 
     * @return EnvVars <p>环境专属环境变量。不传则保持不变；传入（包括空数组）则全量替换：未出现在列表中的变量会被删除，新 Key 会新增</p>
     */
    public EnvironmentVariableInput [] getEnvVars() {
        return this.EnvVars;
    }

    /**
     * Set <p>环境专属环境变量。不传则保持不变；传入（包括空数组）则全量替换：未出现在列表中的变量会被删除，新 Key 会新增</p>
     * @param EnvVars <p>环境专属环境变量。不传则保持不变；传入（包括空数组）则全量替换：未出现在列表中的变量会被删除，新 Key 会新增</p>
     */
    public void setEnvVars(EnvironmentVariableInput [] EnvVars) {
        this.EnvVars = EnvVars;
    }

    public ModifyEnvironmentRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModifyEnvironmentRequest(ModifyEnvironmentRequest source) {
        if (source.ZoneId != null) {
            this.ZoneId = new String(source.ZoneId);
        }
        if (source.ProjectId != null) {
            this.ProjectId = new String(source.ProjectId);
        }
        if (source.Slug != null) {
            this.Slug = new String(source.Slug);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Branches != null) {
            this.Branches = new String[source.Branches.length];
            for (int i = 0; i < source.Branches.length; i++) {
                this.Branches[i] = new String(source.Branches[i]);
            }
        }
        if (source.AutoDeploy != null) {
            this.AutoDeploy = new Boolean(source.AutoDeploy);
        }
        if (source.EnvVars != null) {
            this.EnvVars = new EnvironmentVariableInput[source.EnvVars.length];
            for (int i = 0; i < source.EnvVars.length; i++) {
                this.EnvVars[i] = new EnvironmentVariableInput(source.EnvVars[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ZoneId", this.ZoneId);
        this.setParamSimple(map, prefix + "ProjectId", this.ProjectId);
        this.setParamSimple(map, prefix + "Slug", this.Slug);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArraySimple(map, prefix + "Branches.", this.Branches);
        this.setParamSimple(map, prefix + "AutoDeploy", this.AutoDeploy);
        this.setParamArrayObj(map, prefix + "EnvVars.", this.EnvVars);

    }
}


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
package com.tencentcloudapi.tione.v20211111.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EvaluationCustomSpec extends AbstractModel {

    /**
    * ID
    */
    @SerializedName("SpecId")
    @Expose
    private String SpecId;

    /**
    * 名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 创建者主账号
    */
    @SerializedName("Uin")
    @Expose
    private String Uin;

    /**
    * 创建者子账号
    */
    @SerializedName("SubUin")
    @Expose
    private String SubUin;

    /**
    * 创建者名称
    */
    @SerializedName("SubUinName")
    @Expose
    private String SubUinName;

    /**
    * 创建时间（RFC3339）
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 更新时间（RFC3339）
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 标签
    */
    @SerializedName("Tags")
    @Expose
    private Tag [] Tags;

    /**
    * 镜像
    */
    @SerializedName("ImageInfo")
    @Expose
    private ImageInfo ImageInfo;

    /**
    * 启动命令
    */
    @SerializedName("StartCommand")
    @Expose
    private String StartCommand;

    /**
    * 环境变量
    */
    @SerializedName("Envs")
    @Expose
    private EvaluationFrameworkEnv [] Envs;

    /**
    * 挂载配置
    */
    @SerializedName("MountSpecs")
    @Expose
    private EvaluationMountSpec [] MountSpecs;

    /**
    * 用户备注
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 资源所属工作空间 ID，默认空间为 "0"；仅列表查询返回，创建与编辑时忽略本字段
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
     * Get ID 
     * @return SpecId ID
     */
    public String getSpecId() {
        return this.SpecId;
    }

    /**
     * Set ID
     * @param SpecId ID
     */
    public void setSpecId(String SpecId) {
        this.SpecId = SpecId;
    }

    /**
     * Get 名称 
     * @return Name 名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 名称
     * @param Name 名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 创建者主账号 
     * @return Uin 创建者主账号
     */
    public String getUin() {
        return this.Uin;
    }

    /**
     * Set 创建者主账号
     * @param Uin 创建者主账号
     */
    public void setUin(String Uin) {
        this.Uin = Uin;
    }

    /**
     * Get 创建者子账号 
     * @return SubUin 创建者子账号
     */
    public String getSubUin() {
        return this.SubUin;
    }

    /**
     * Set 创建者子账号
     * @param SubUin 创建者子账号
     */
    public void setSubUin(String SubUin) {
        this.SubUin = SubUin;
    }

    /**
     * Get 创建者名称 
     * @return SubUinName 创建者名称
     */
    public String getSubUinName() {
        return this.SubUinName;
    }

    /**
     * Set 创建者名称
     * @param SubUinName 创建者名称
     */
    public void setSubUinName(String SubUinName) {
        this.SubUinName = SubUinName;
    }

    /**
     * Get 创建时间（RFC3339） 
     * @return CreateTime 创建时间（RFC3339）
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间（RFC3339）
     * @param CreateTime 创建时间（RFC3339）
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 更新时间（RFC3339） 
     * @return UpdateTime 更新时间（RFC3339）
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间（RFC3339）
     * @param UpdateTime 更新时间（RFC3339）
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get 标签 
     * @return Tags 标签
     */
    public Tag [] getTags() {
        return this.Tags;
    }

    /**
     * Set 标签
     * @param Tags 标签
     */
    public void setTags(Tag [] Tags) {
        this.Tags = Tags;
    }

    /**
     * Get 镜像 
     * @return ImageInfo 镜像
     */
    public ImageInfo getImageInfo() {
        return this.ImageInfo;
    }

    /**
     * Set 镜像
     * @param ImageInfo 镜像
     */
    public void setImageInfo(ImageInfo ImageInfo) {
        this.ImageInfo = ImageInfo;
    }

    /**
     * Get 启动命令 
     * @return StartCommand 启动命令
     */
    public String getStartCommand() {
        return this.StartCommand;
    }

    /**
     * Set 启动命令
     * @param StartCommand 启动命令
     */
    public void setStartCommand(String StartCommand) {
        this.StartCommand = StartCommand;
    }

    /**
     * Get 环境变量 
     * @return Envs 环境变量
     */
    public EvaluationFrameworkEnv [] getEnvs() {
        return this.Envs;
    }

    /**
     * Set 环境变量
     * @param Envs 环境变量
     */
    public void setEnvs(EvaluationFrameworkEnv [] Envs) {
        this.Envs = Envs;
    }

    /**
     * Get 挂载配置 
     * @return MountSpecs 挂载配置
     */
    public EvaluationMountSpec [] getMountSpecs() {
        return this.MountSpecs;
    }

    /**
     * Set 挂载配置
     * @param MountSpecs 挂载配置
     */
    public void setMountSpecs(EvaluationMountSpec [] MountSpecs) {
        this.MountSpecs = MountSpecs;
    }

    /**
     * Get 用户备注 
     * @return Description 用户备注
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 用户备注
     * @param Description 用户备注
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 资源所属工作空间 ID，默认空间为 "0"；仅列表查询返回，创建与编辑时忽略本字段 
     * @return TiProjectId 资源所属工作空间 ID，默认空间为 "0"；仅列表查询返回，创建与编辑时忽略本字段
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set 资源所属工作空间 ID，默认空间为 "0"；仅列表查询返回，创建与编辑时忽略本字段
     * @param TiProjectId 资源所属工作空间 ID，默认空间为 "0"；仅列表查询返回，创建与编辑时忽略本字段
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    public EvaluationCustomSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationCustomSpec(EvaluationCustomSpec source) {
        if (source.SpecId != null) {
            this.SpecId = new String(source.SpecId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Uin != null) {
            this.Uin = new String(source.Uin);
        }
        if (source.SubUin != null) {
            this.SubUin = new String(source.SubUin);
        }
        if (source.SubUinName != null) {
            this.SubUinName = new String(source.SubUinName);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Tags != null) {
            this.Tags = new Tag[source.Tags.length];
            for (int i = 0; i < source.Tags.length; i++) {
                this.Tags[i] = new Tag(source.Tags[i]);
            }
        }
        if (source.ImageInfo != null) {
            this.ImageInfo = new ImageInfo(source.ImageInfo);
        }
        if (source.StartCommand != null) {
            this.StartCommand = new String(source.StartCommand);
        }
        if (source.Envs != null) {
            this.Envs = new EvaluationFrameworkEnv[source.Envs.length];
            for (int i = 0; i < source.Envs.length; i++) {
                this.Envs[i] = new EvaluationFrameworkEnv(source.Envs[i]);
            }
        }
        if (source.MountSpecs != null) {
            this.MountSpecs = new EvaluationMountSpec[source.MountSpecs.length];
            for (int i = 0; i < source.MountSpecs.length; i++) {
                this.MountSpecs[i] = new EvaluationMountSpec(source.MountSpecs[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SpecId", this.SpecId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Uin", this.Uin);
        this.setParamSimple(map, prefix + "SubUin", this.SubUin);
        this.setParamSimple(map, prefix + "SubUinName", this.SubUinName);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamArrayObj(map, prefix + "Tags.", this.Tags);
        this.setParamObj(map, prefix + "ImageInfo.", this.ImageInfo);
        this.setParamSimple(map, prefix + "StartCommand", this.StartCommand);
        this.setParamArrayObj(map, prefix + "Envs.", this.Envs);
        this.setParamArrayObj(map, prefix + "MountSpecs.", this.MountSpecs);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);

    }
}


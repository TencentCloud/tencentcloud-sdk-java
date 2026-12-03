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

public class EvaluationTemplate extends AbstractModel {

    /**
    * <p>评测模板ID</p>
    */
    @SerializedName("EvaluationTemplateId")
    @Expose
    private String EvaluationTemplateId;

    /**
    * <p>类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)</p>
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * <p>评测模板名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头</p>
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * <p>【入参】评测模板对评测集的引用，以及独立出来可修改的部分</p>
    */
    @SerializedName("EvaluationSetReferenceList")
    @Expose
    private EvaluationSetReference [] EvaluationSetReferenceList;

    /**
    * <p>【出参】评测项列表</p>
    */
    @SerializedName("EvaluationSetList")
    @Expose
    private EvaluationSet [] EvaluationSetList;

    /**
    * <p>创建者信息</p>
    */
    @SerializedName("Creator")
    @Expose
    private UserBriefInfo Creator;

    /**
    * <p>负责人列表</p>
    */
    @SerializedName("AdministratorList")
    @Expose
    private UserBriefInfo [] AdministratorList;

    /**
    * <p>备注，最大长度512</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>更新时间</p>
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * <p>重复运行次数</p>
    */
    @SerializedName("Repetition")
    @Expose
    private Long Repetition;

    /**
    * <p>创建时间</p>
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * <p>评测配置</p>
    */
    @SerializedName("PerformanceEvaluationConfigList")
    @Expose
    private PerformanceEvaluationConfig [] PerformanceEvaluationConfigList;

    /**
    * <p>评测使用资源</p>
    */
    @SerializedName("JobResource")
    @Expose
    private EvaluationResource JobResource;

    /**
     * Get <p>评测模板ID</p> 
     * @return EvaluationTemplateId <p>评测模板ID</p>
     */
    public String getEvaluationTemplateId() {
        return this.EvaluationTemplateId;
    }

    /**
     * Set <p>评测模板ID</p>
     * @param EvaluationTemplateId <p>评测模板ID</p>
     */
    public void setEvaluationTemplateId(String EvaluationTemplateId) {
        this.EvaluationTemplateId = EvaluationTemplateId;
    }

    /**
     * Get <p>类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)</p> 
     * @return Category <p>类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)</p>
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set <p>类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)</p>
     * @param Category <p>类型：CAPABILITY(功能)、EFFICIENCY(性能)、QUALITY(效果)</p>
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get <p>评测模板名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头</p> 
     * @return Name <p>评测模板名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头</p>
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set <p>评测模板名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头</p>
     * @param Name <p>评测模板名称，不超过60个字符，仅支持中英文、数字、下划线、短横、英文句号和空格，只能以中英文、数字开头</p>
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get <p>【入参】评测模板对评测集的引用，以及独立出来可修改的部分</p> 
     * @return EvaluationSetReferenceList <p>【入参】评测模板对评测集的引用，以及独立出来可修改的部分</p>
     */
    public EvaluationSetReference [] getEvaluationSetReferenceList() {
        return this.EvaluationSetReferenceList;
    }

    /**
     * Set <p>【入参】评测模板对评测集的引用，以及独立出来可修改的部分</p>
     * @param EvaluationSetReferenceList <p>【入参】评测模板对评测集的引用，以及独立出来可修改的部分</p>
     */
    public void setEvaluationSetReferenceList(EvaluationSetReference [] EvaluationSetReferenceList) {
        this.EvaluationSetReferenceList = EvaluationSetReferenceList;
    }

    /**
     * Get <p>【出参】评测项列表</p> 
     * @return EvaluationSetList <p>【出参】评测项列表</p>
     */
    public EvaluationSet [] getEvaluationSetList() {
        return this.EvaluationSetList;
    }

    /**
     * Set <p>【出参】评测项列表</p>
     * @param EvaluationSetList <p>【出参】评测项列表</p>
     */
    public void setEvaluationSetList(EvaluationSet [] EvaluationSetList) {
        this.EvaluationSetList = EvaluationSetList;
    }

    /**
     * Get <p>创建者信息</p> 
     * @return Creator <p>创建者信息</p>
     */
    public UserBriefInfo getCreator() {
        return this.Creator;
    }

    /**
     * Set <p>创建者信息</p>
     * @param Creator <p>创建者信息</p>
     */
    public void setCreator(UserBriefInfo Creator) {
        this.Creator = Creator;
    }

    /**
     * Get <p>负责人列表</p> 
     * @return AdministratorList <p>负责人列表</p>
     */
    public UserBriefInfo [] getAdministratorList() {
        return this.AdministratorList;
    }

    /**
     * Set <p>负责人列表</p>
     * @param AdministratorList <p>负责人列表</p>
     */
    public void setAdministratorList(UserBriefInfo [] AdministratorList) {
        this.AdministratorList = AdministratorList;
    }

    /**
     * Get <p>备注，最大长度512</p> 
     * @return Description <p>备注，最大长度512</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>备注，最大长度512</p>
     * @param Description <p>备注，最大长度512</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>更新时间</p> 
     * @return UpdateTime <p>更新时间</p>
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set <p>更新时间</p>
     * @param UpdateTime <p>更新时间</p>
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get <p>重复运行次数</p> 
     * @return Repetition <p>重复运行次数</p>
     */
    public Long getRepetition() {
        return this.Repetition;
    }

    /**
     * Set <p>重复运行次数</p>
     * @param Repetition <p>重复运行次数</p>
     */
    public void setRepetition(Long Repetition) {
        this.Repetition = Repetition;
    }

    /**
     * Get <p>创建时间</p> 
     * @return CreateTime <p>创建时间</p>
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set <p>创建时间</p>
     * @param CreateTime <p>创建时间</p>
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get <p>评测配置</p> 
     * @return PerformanceEvaluationConfigList <p>评测配置</p>
     */
    public PerformanceEvaluationConfig [] getPerformanceEvaluationConfigList() {
        return this.PerformanceEvaluationConfigList;
    }

    /**
     * Set <p>评测配置</p>
     * @param PerformanceEvaluationConfigList <p>评测配置</p>
     */
    public void setPerformanceEvaluationConfigList(PerformanceEvaluationConfig [] PerformanceEvaluationConfigList) {
        this.PerformanceEvaluationConfigList = PerformanceEvaluationConfigList;
    }

    /**
     * Get <p>评测使用资源</p> 
     * @return JobResource <p>评测使用资源</p>
     */
    public EvaluationResource getJobResource() {
        return this.JobResource;
    }

    /**
     * Set <p>评测使用资源</p>
     * @param JobResource <p>评测使用资源</p>
     */
    public void setJobResource(EvaluationResource JobResource) {
        this.JobResource = JobResource;
    }

    public EvaluationTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationTemplate(EvaluationTemplate source) {
        if (source.EvaluationTemplateId != null) {
            this.EvaluationTemplateId = new String(source.EvaluationTemplateId);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.EvaluationSetReferenceList != null) {
            this.EvaluationSetReferenceList = new EvaluationSetReference[source.EvaluationSetReferenceList.length];
            for (int i = 0; i < source.EvaluationSetReferenceList.length; i++) {
                this.EvaluationSetReferenceList[i] = new EvaluationSetReference(source.EvaluationSetReferenceList[i]);
            }
        }
        if (source.EvaluationSetList != null) {
            this.EvaluationSetList = new EvaluationSet[source.EvaluationSetList.length];
            for (int i = 0; i < source.EvaluationSetList.length; i++) {
                this.EvaluationSetList[i] = new EvaluationSet(source.EvaluationSetList[i]);
            }
        }
        if (source.Creator != null) {
            this.Creator = new UserBriefInfo(source.Creator);
        }
        if (source.AdministratorList != null) {
            this.AdministratorList = new UserBriefInfo[source.AdministratorList.length];
            for (int i = 0; i < source.AdministratorList.length; i++) {
                this.AdministratorList[i] = new UserBriefInfo(source.AdministratorList[i]);
            }
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.Repetition != null) {
            this.Repetition = new Long(source.Repetition);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.PerformanceEvaluationConfigList != null) {
            this.PerformanceEvaluationConfigList = new PerformanceEvaluationConfig[source.PerformanceEvaluationConfigList.length];
            for (int i = 0; i < source.PerformanceEvaluationConfigList.length; i++) {
                this.PerformanceEvaluationConfigList[i] = new PerformanceEvaluationConfig(source.PerformanceEvaluationConfigList[i]);
            }
        }
        if (source.JobResource != null) {
            this.JobResource = new EvaluationResource(source.JobResource);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationTemplateId", this.EvaluationTemplateId);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "EvaluationSetReferenceList.", this.EvaluationSetReferenceList);
        this.setParamArrayObj(map, prefix + "EvaluationSetList.", this.EvaluationSetList);
        this.setParamObj(map, prefix + "Creator.", this.Creator);
        this.setParamArrayObj(map, prefix + "AdministratorList.", this.AdministratorList);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "Repetition", this.Repetition);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamArrayObj(map, prefix + "PerformanceEvaluationConfigList.", this.PerformanceEvaluationConfigList);
        this.setParamObj(map, prefix + "JobResource.", this.JobResource);

    }
}


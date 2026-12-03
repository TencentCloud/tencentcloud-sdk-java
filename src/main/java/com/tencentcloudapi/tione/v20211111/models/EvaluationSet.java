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

public class EvaluationSet extends AbstractModel {

    /**
    * 评测集ID
    */
    @SerializedName("EvaluationSetId")
    @Expose
    private String EvaluationSetId;

    /**
    * 评测模式
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * 名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 评测集
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
    * 创建者
    */
    @SerializedName("Creator")
    @Expose
    private UserBriefInfo Creator;

    /**
    * 负责人
    */
    @SerializedName("AdministratorList")
    @Expose
    private UserBriefInfo [] AdministratorList;

    /**
    * 备注
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * 评测集标签
    */
    @SerializedName("KeywordList")
    @Expose
    private String [] KeywordList;

    /**
    * 更新时间
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
    * 创建时间
    */
    @SerializedName("CreateTime")
    @Expose
    private String CreateTime;

    /**
    * 来源
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * 资源说明，示例：推荐 CPU 4核、内存 8G
    */
    @SerializedName("ResourceRemark")
    @Expose
    private String ResourceRemark;

    /**
    * 类型
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 用于记录性能评测的评测项中用户关注的指标
    */
    @SerializedName("PerformanceEvaluationMetricNameList")
    @Expose
    private MetricIntro [] PerformanceEvaluationMetricNameList;

    /**
    * 数据集就绪状态；CLS 日志数据回放评测项创建后，日志数据在后台异步拉取，本字段反映拉取进度 "PULLING": 数据集拉取中（尚未就绪） "READY":   数据集已就绪 "FAILED":  数据集拉取失败
    */
    @SerializedName("DatasetStatus")
    @Expose
    private String DatasetStatus;

    /**
    * DatasetStatus 为 `FAILED` 时的失败原因
    */
    @SerializedName("DatasetFailureReason")
    @Expose
    private String DatasetFailureReason;

    /**
     * Get 评测集ID 
     * @return EvaluationSetId 评测集ID
     */
    public String getEvaluationSetId() {
        return this.EvaluationSetId;
    }

    /**
     * Set 评测集ID
     * @param EvaluationSetId 评测集ID
     */
    public void setEvaluationSetId(String EvaluationSetId) {
        this.EvaluationSetId = EvaluationSetId;
    }

    /**
     * Get 评测模式 
     * @return Mode 评测模式
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set 评测模式
     * @param Mode 评测模式
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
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
     * Get 评测集 
     * @return Dataset 评测集
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set 评测集
     * @param Dataset 评测集
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    /**
     * Get 创建者 
     * @return Creator 创建者
     */
    public UserBriefInfo getCreator() {
        return this.Creator;
    }

    /**
     * Set 创建者
     * @param Creator 创建者
     */
    public void setCreator(UserBriefInfo Creator) {
        this.Creator = Creator;
    }

    /**
     * Get 负责人 
     * @return AdministratorList 负责人
     */
    public UserBriefInfo [] getAdministratorList() {
        return this.AdministratorList;
    }

    /**
     * Set 负责人
     * @param AdministratorList 负责人
     */
    public void setAdministratorList(UserBriefInfo [] AdministratorList) {
        this.AdministratorList = AdministratorList;
    }

    /**
     * Get 备注 
     * @return Description 备注
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set 备注
     * @param Description 备注
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get 评测集标签 
     * @return KeywordList 评测集标签
     */
    public String [] getKeywordList() {
        return this.KeywordList;
    }

    /**
     * Set 评测集标签
     * @param KeywordList 评测集标签
     */
    public void setKeywordList(String [] KeywordList) {
        this.KeywordList = KeywordList;
    }

    /**
     * Get 更新时间 
     * @return UpdateTime 更新时间
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 更新时间
     * @param UpdateTime 更新时间
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    /**
     * Get 创建时间 
     * @return CreateTime 创建时间
     */
    public String getCreateTime() {
        return this.CreateTime;
    }

    /**
     * Set 创建时间
     * @param CreateTime 创建时间
     */
    public void setCreateTime(String CreateTime) {
        this.CreateTime = CreateTime;
    }

    /**
     * Get 来源 
     * @return Source 来源
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set 来源
     * @param Source 来源
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get 资源说明，示例：推荐 CPU 4核、内存 8G 
     * @return ResourceRemark 资源说明，示例：推荐 CPU 4核、内存 8G
     */
    public String getResourceRemark() {
        return this.ResourceRemark;
    }

    /**
     * Set 资源说明，示例：推荐 CPU 4核、内存 8G
     * @param ResourceRemark 资源说明，示例：推荐 CPU 4核、内存 8G
     */
    public void setResourceRemark(String ResourceRemark) {
        this.ResourceRemark = ResourceRemark;
    }

    /**
     * Get 类型 
     * @return Category 类型
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 类型
     * @param Category 类型
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 用于记录性能评测的评测项中用户关注的指标 
     * @return PerformanceEvaluationMetricNameList 用于记录性能评测的评测项中用户关注的指标
     */
    public MetricIntro [] getPerformanceEvaluationMetricNameList() {
        return this.PerformanceEvaluationMetricNameList;
    }

    /**
     * Set 用于记录性能评测的评测项中用户关注的指标
     * @param PerformanceEvaluationMetricNameList 用于记录性能评测的评测项中用户关注的指标
     */
    public void setPerformanceEvaluationMetricNameList(MetricIntro [] PerformanceEvaluationMetricNameList) {
        this.PerformanceEvaluationMetricNameList = PerformanceEvaluationMetricNameList;
    }

    /**
     * Get 数据集就绪状态；CLS 日志数据回放评测项创建后，日志数据在后台异步拉取，本字段反映拉取进度 "PULLING": 数据集拉取中（尚未就绪） "READY":   数据集已就绪 "FAILED":  数据集拉取失败 
     * @return DatasetStatus 数据集就绪状态；CLS 日志数据回放评测项创建后，日志数据在后台异步拉取，本字段反映拉取进度 "PULLING": 数据集拉取中（尚未就绪） "READY":   数据集已就绪 "FAILED":  数据集拉取失败
     */
    public String getDatasetStatus() {
        return this.DatasetStatus;
    }

    /**
     * Set 数据集就绪状态；CLS 日志数据回放评测项创建后，日志数据在后台异步拉取，本字段反映拉取进度 "PULLING": 数据集拉取中（尚未就绪） "READY":   数据集已就绪 "FAILED":  数据集拉取失败
     * @param DatasetStatus 数据集就绪状态；CLS 日志数据回放评测项创建后，日志数据在后台异步拉取，本字段反映拉取进度 "PULLING": 数据集拉取中（尚未就绪） "READY":   数据集已就绪 "FAILED":  数据集拉取失败
     */
    public void setDatasetStatus(String DatasetStatus) {
        this.DatasetStatus = DatasetStatus;
    }

    /**
     * Get DatasetStatus 为 `FAILED` 时的失败原因 
     * @return DatasetFailureReason DatasetStatus 为 `FAILED` 时的失败原因
     */
    public String getDatasetFailureReason() {
        return this.DatasetFailureReason;
    }

    /**
     * Set DatasetStatus 为 `FAILED` 时的失败原因
     * @param DatasetFailureReason DatasetStatus 为 `FAILED` 时的失败原因
     */
    public void setDatasetFailureReason(String DatasetFailureReason) {
        this.DatasetFailureReason = DatasetFailureReason;
    }

    public EvaluationSet() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EvaluationSet(EvaluationSet source) {
        if (source.EvaluationSetId != null) {
            this.EvaluationSetId = new String(source.EvaluationSetId);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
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
        if (source.KeywordList != null) {
            this.KeywordList = new String[source.KeywordList.length];
            for (int i = 0; i < source.KeywordList.length; i++) {
                this.KeywordList[i] = new String(source.KeywordList[i]);
            }
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
        if (source.CreateTime != null) {
            this.CreateTime = new String(source.CreateTime);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.ResourceRemark != null) {
            this.ResourceRemark = new String(source.ResourceRemark);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.PerformanceEvaluationMetricNameList != null) {
            this.PerformanceEvaluationMetricNameList = new MetricIntro[source.PerformanceEvaluationMetricNameList.length];
            for (int i = 0; i < source.PerformanceEvaluationMetricNameList.length; i++) {
                this.PerformanceEvaluationMetricNameList[i] = new MetricIntro(source.PerformanceEvaluationMetricNameList[i]);
            }
        }
        if (source.DatasetStatus != null) {
            this.DatasetStatus = new String(source.DatasetStatus);
        }
        if (source.DatasetFailureReason != null) {
            this.DatasetFailureReason = new String(source.DatasetFailureReason);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationSetId", this.EvaluationSetId);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);
        this.setParamObj(map, prefix + "Creator.", this.Creator);
        this.setParamArrayObj(map, prefix + "AdministratorList.", this.AdministratorList);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamArraySimple(map, prefix + "KeywordList.", this.KeywordList);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);
        this.setParamSimple(map, prefix + "CreateTime", this.CreateTime);
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamSimple(map, prefix + "ResourceRemark", this.ResourceRemark);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamArrayObj(map, prefix + "PerformanceEvaluationMetricNameList.", this.PerformanceEvaluationMetricNameList);
        this.setParamSimple(map, prefix + "DatasetStatus", this.DatasetStatus);
        this.setParamSimple(map, prefix + "DatasetFailureReason", this.DatasetFailureReason);

    }
}


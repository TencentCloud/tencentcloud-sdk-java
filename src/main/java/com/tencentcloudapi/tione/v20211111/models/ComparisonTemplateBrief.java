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

public class ComparisonTemplateBrief extends AbstractModel {

    /**
    * 评测模板ID
    */
    @SerializedName("EvaluationTemplateId")
    @Expose
    private String EvaluationTemplateId;

    /**
    * 评测模板名称，取任务创建时的名称快照；模板改名或删除后仍按创建时的名称展示
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
     * Get 评测模板ID 
     * @return EvaluationTemplateId 评测模板ID
     */
    public String getEvaluationTemplateId() {
        return this.EvaluationTemplateId;
    }

    /**
     * Set 评测模板ID
     * @param EvaluationTemplateId 评测模板ID
     */
    public void setEvaluationTemplateId(String EvaluationTemplateId) {
        this.EvaluationTemplateId = EvaluationTemplateId;
    }

    /**
     * Get 评测模板名称，取任务创建时的名称快照；模板改名或删除后仍按创建时的名称展示 
     * @return Name 评测模板名称，取任务创建时的名称快照；模板改名或删除后仍按创建时的名称展示
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 评测模板名称，取任务创建时的名称快照；模板改名或删除后仍按创建时的名称展示
     * @param Name 评测模板名称，取任务创建时的名称快照；模板改名或删除后仍按创建时的名称展示
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测 
     * @return Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     * @param Category 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    public ComparisonTemplateBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonTemplateBrief(ComparisonTemplateBrief source) {
        if (source.EvaluationTemplateId != null) {
            this.EvaluationTemplateId = new String(source.EvaluationTemplateId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "EvaluationTemplateId", this.EvaluationTemplateId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Category", this.Category);

    }
}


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

public class ComparisonTaskGroup extends AbstractModel {

    /**
    * 模型身份
    */
    @SerializedName("Model")
    @Expose
    private ComparisonModelIdentity Model;

    /**
    * 评测类别，QUALITY 为效果评测、EFFICIENCY 为性能评测
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 该分组使用的评测模板
    */
    @SerializedName("Template")
    @Expose
    private ComparisonTemplateBrief Template;

    /**
    * 当前用于对比的执行记录；请求未指定时取该分组排序第一的执行记录
    */
    @SerializedName("CurrentTask")
    @Expose
    private ComparisonTaskOption CurrentTask;

    /**
    * 当前分组全部有权限、状态为 COMPLETED 的 execution 元信息
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Tasks")
    @Expose
    private ComparisonTaskOption [] Tasks;

    /**
     * Get 模型身份 
     * @return Model 模型身份
     */
    public ComparisonModelIdentity getModel() {
        return this.Model;
    }

    /**
     * Set 模型身份
     * @param Model 模型身份
     */
    public void setModel(ComparisonModelIdentity Model) {
        this.Model = Model;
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

    /**
     * Get 该分组使用的评测模板 
     * @return Template 该分组使用的评测模板
     */
    public ComparisonTemplateBrief getTemplate() {
        return this.Template;
    }

    /**
     * Set 该分组使用的评测模板
     * @param Template 该分组使用的评测模板
     */
    public void setTemplate(ComparisonTemplateBrief Template) {
        this.Template = Template;
    }

    /**
     * Get 当前用于对比的执行记录；请求未指定时取该分组排序第一的执行记录 
     * @return CurrentTask 当前用于对比的执行记录；请求未指定时取该分组排序第一的执行记录
     */
    public ComparisonTaskOption getCurrentTask() {
        return this.CurrentTask;
    }

    /**
     * Set 当前用于对比的执行记录；请求未指定时取该分组排序第一的执行记录
     * @param CurrentTask 当前用于对比的执行记录；请求未指定时取该分组排序第一的执行记录
     */
    public void setCurrentTask(ComparisonTaskOption CurrentTask) {
        this.CurrentTask = CurrentTask;
    }

    /**
     * Get 当前分组全部有权限、状态为 COMPLETED 的 execution 元信息
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Tasks 当前分组全部有权限、状态为 COMPLETED 的 execution 元信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ComparisonTaskOption [] getTasks() {
        return this.Tasks;
    }

    /**
     * Set 当前分组全部有权限、状态为 COMPLETED 的 execution 元信息
注意：此字段可能返回 null，表示取不到有效值。
     * @param Tasks 当前分组全部有权限、状态为 COMPLETED 的 execution 元信息
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTasks(ComparisonTaskOption [] Tasks) {
        this.Tasks = Tasks;
    }

    public ComparisonTaskGroup() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComparisonTaskGroup(ComparisonTaskGroup source) {
        if (source.Model != null) {
            this.Model = new ComparisonModelIdentity(source.Model);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.Template != null) {
            this.Template = new ComparisonTemplateBrief(source.Template);
        }
        if (source.CurrentTask != null) {
            this.CurrentTask = new ComparisonTaskOption(source.CurrentTask);
        }
        if (source.Tasks != null) {
            this.Tasks = new ComparisonTaskOption[source.Tasks.length];
            for (int i = 0; i < source.Tasks.length; i++) {
                this.Tasks[i] = new ComparisonTaskOption(source.Tasks[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamObj(map, prefix + "Template.", this.Template);
        this.setParamObj(map, prefix + "CurrentTask.", this.CurrentTask);
        this.setParamArrayObj(map, prefix + "Tasks.", this.Tasks);

    }
}


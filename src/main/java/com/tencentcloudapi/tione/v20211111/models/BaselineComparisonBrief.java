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

public class BaselineComparisonBrief extends AbstractModel {

    /**
    * 基线ID
    */
    @SerializedName("BaselineId")
    @Expose
    private String BaselineId;

    /**
    * 基线名称
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * 基线类别，只会是 QUALITY 或 EFFICIENCY；CAPABILITY 基线不参与对比
    */
    @SerializedName("Category")
    @Expose
    private String Category;

    /**
    * 基线更新时间
    */
    @SerializedName("UpdateTime")
    @Expose
    private String UpdateTime;

    /**
     * Get 基线ID 
     * @return BaselineId 基线ID
     */
    public String getBaselineId() {
        return this.BaselineId;
    }

    /**
     * Set 基线ID
     * @param BaselineId 基线ID
     */
    public void setBaselineId(String BaselineId) {
        this.BaselineId = BaselineId;
    }

    /**
     * Get 基线名称 
     * @return Name 基线名称
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set 基线名称
     * @param Name 基线名称
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get 基线类别，只会是 QUALITY 或 EFFICIENCY；CAPABILITY 基线不参与对比 
     * @return Category 基线类别，只会是 QUALITY 或 EFFICIENCY；CAPABILITY 基线不参与对比
     */
    public String getCategory() {
        return this.Category;
    }

    /**
     * Set 基线类别，只会是 QUALITY 或 EFFICIENCY；CAPABILITY 基线不参与对比
     * @param Category 基线类别，只会是 QUALITY 或 EFFICIENCY；CAPABILITY 基线不参与对比
     */
    public void setCategory(String Category) {
        this.Category = Category;
    }

    /**
     * Get 基线更新时间 
     * @return UpdateTime 基线更新时间
     */
    public String getUpdateTime() {
        return this.UpdateTime;
    }

    /**
     * Set 基线更新时间
     * @param UpdateTime 基线更新时间
     */
    public void setUpdateTime(String UpdateTime) {
        this.UpdateTime = UpdateTime;
    }

    public BaselineComparisonBrief() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BaselineComparisonBrief(BaselineComparisonBrief source) {
        if (source.BaselineId != null) {
            this.BaselineId = new String(source.BaselineId);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Category != null) {
            this.Category = new String(source.Category);
        }
        if (source.UpdateTime != null) {
            this.UpdateTime = new String(source.UpdateTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "BaselineId", this.BaselineId);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Category", this.Category);
        this.setParamSimple(map, prefix + "UpdateTime", this.UpdateTime);

    }
}


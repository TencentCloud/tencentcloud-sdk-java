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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class UpdateTagValueInfo extends AbstractModel {

    /**
    * 标签值ID（必填）；0 表示新增；来源：ListTags 返回的 Items[].TagValues[].TagValueId
    */
    @SerializedName("TagValueId")
    @Expose
    private Long TagValueId;

    /**
    * 标签值内容（可选，不传则保持原值）
    */
    @SerializedName("TagValue")
    @Expose
    private String TagValue;

    /**
    * 标签值权重（可选，不传则保持原值）
    */
    @SerializedName("Weight")
    @Expose
    private Long Weight;

    /**
    * 删除标志：true-删除该标签值，false-保留
    */
    @SerializedName("DeleteFlag")
    @Expose
    private Boolean DeleteFlag;

    /**
     * Get 标签值ID（必填）；0 表示新增；来源：ListTags 返回的 Items[].TagValues[].TagValueId 
     * @return TagValueId 标签值ID（必填）；0 表示新增；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public Long getTagValueId() {
        return this.TagValueId;
    }

    /**
     * Set 标签值ID（必填）；0 表示新增；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     * @param TagValueId 标签值ID（必填）；0 表示新增；来源：ListTags 返回的 Items[].TagValues[].TagValueId
     */
    public void setTagValueId(Long TagValueId) {
        this.TagValueId = TagValueId;
    }

    /**
     * Get 标签值内容（可选，不传则保持原值） 
     * @return TagValue 标签值内容（可选，不传则保持原值）
     */
    public String getTagValue() {
        return this.TagValue;
    }

    /**
     * Set 标签值内容（可选，不传则保持原值）
     * @param TagValue 标签值内容（可选，不传则保持原值）
     */
    public void setTagValue(String TagValue) {
        this.TagValue = TagValue;
    }

    /**
     * Get 标签值权重（可选，不传则保持原值） 
     * @return Weight 标签值权重（可选，不传则保持原值）
     */
    public Long getWeight() {
        return this.Weight;
    }

    /**
     * Set 标签值权重（可选，不传则保持原值）
     * @param Weight 标签值权重（可选，不传则保持原值）
     */
    public void setWeight(Long Weight) {
        this.Weight = Weight;
    }

    /**
     * Get 删除标志：true-删除该标签值，false-保留 
     * @return DeleteFlag 删除标志：true-删除该标签值，false-保留
     */
    public Boolean getDeleteFlag() {
        return this.DeleteFlag;
    }

    /**
     * Set 删除标志：true-删除该标签值，false-保留
     * @param DeleteFlag 删除标志：true-删除该标签值，false-保留
     */
    public void setDeleteFlag(Boolean DeleteFlag) {
        this.DeleteFlag = DeleteFlag;
    }

    public UpdateTagValueInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public UpdateTagValueInfo(UpdateTagValueInfo source) {
        if (source.TagValueId != null) {
            this.TagValueId = new Long(source.TagValueId);
        }
        if (source.TagValue != null) {
            this.TagValue = new String(source.TagValue);
        }
        if (source.Weight != null) {
            this.Weight = new Long(source.Weight);
        }
        if (source.DeleteFlag != null) {
            this.DeleteFlag = new Boolean(source.DeleteFlag);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TagValueId", this.TagValueId);
        this.setParamSimple(map, prefix + "TagValue", this.TagValue);
        this.setParamSimple(map, prefix + "Weight", this.Weight);
        this.setParamSimple(map, prefix + "DeleteFlag", this.DeleteFlag);

    }
}


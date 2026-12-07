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

public class ListSemanticModelsRsp extends AbstractModel {

    /**
    * 模型列表
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Models")
    @Expose
    private SemanticModelVO [] Models;

    /**
    * 总数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * 页码
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PageNumber")
    @Expose
    private Long PageNumber;

    /**
    * 每页大小
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PageSize")
    @Expose
    private Long PageSize;

    /**
    * 已发布总数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublishTotalCount")
    @Expose
    private Long PublishTotalCount;

    /**
    * 已下线总数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("DisableTotalCount")
    @Expose
    private Long DisableTotalCount;

    /**
    * 满足查询条件的数据总页数
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TotalPageNumber")
    @Expose
    private Long TotalPageNumber;

    /**
    * 模型列表，与 Models 字段内容相同
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Items")
    @Expose
    private SemanticModelVO [] Items;

    /**
     * Get 模型列表
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Models 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SemanticModelVO [] getModels() {
        return this.Models;
    }

    /**
     * Set 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     * @param Models 模型列表
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModels(SemanticModelVO [] Models) {
        this.Models = Models;
    }

    /**
     * Get 总数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalCount 总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set 总数
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalCount 总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get 页码
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PageNumber 页码
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPageNumber() {
        return this.PageNumber;
    }

    /**
     * Set 页码
注意：此字段可能返回 null，表示取不到有效值。
     * @param PageNumber 页码
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPageNumber(Long PageNumber) {
        this.PageNumber = PageNumber;
    }

    /**
     * Get 每页大小
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PageSize 每页大小
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPageSize() {
        return this.PageSize;
    }

    /**
     * Set 每页大小
注意：此字段可能返回 null，表示取不到有效值。
     * @param PageSize 每页大小
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPageSize(Long PageSize) {
        this.PageSize = PageSize;
    }

    /**
     * Get 已发布总数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublishTotalCount 已发布总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getPublishTotalCount() {
        return this.PublishTotalCount;
    }

    /**
     * Set 已发布总数
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublishTotalCount 已发布总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublishTotalCount(Long PublishTotalCount) {
        this.PublishTotalCount = PublishTotalCount;
    }

    /**
     * Get 已下线总数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return DisableTotalCount 已下线总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getDisableTotalCount() {
        return this.DisableTotalCount;
    }

    /**
     * Set 已下线总数
注意：此字段可能返回 null，表示取不到有效值。
     * @param DisableTotalCount 已下线总数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setDisableTotalCount(Long DisableTotalCount) {
        this.DisableTotalCount = DisableTotalCount;
    }

    /**
     * Get 满足查询条件的数据总页数
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TotalPageNumber 满足查询条件的数据总页数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTotalPageNumber() {
        return this.TotalPageNumber;
    }

    /**
     * Set 满足查询条件的数据总页数
注意：此字段可能返回 null，表示取不到有效值。
     * @param TotalPageNumber 满足查询条件的数据总页数
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTotalPageNumber(Long TotalPageNumber) {
        this.TotalPageNumber = TotalPageNumber;
    }

    /**
     * Get 模型列表，与 Models 字段内容相同
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Items 模型列表，与 Models 字段内容相同
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SemanticModelVO [] getItems() {
        return this.Items;
    }

    /**
     * Set 模型列表，与 Models 字段内容相同
注意：此字段可能返回 null，表示取不到有效值。
     * @param Items 模型列表，与 Models 字段内容相同
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItems(SemanticModelVO [] Items) {
        this.Items = Items;
    }

    public ListSemanticModelsRsp() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ListSemanticModelsRsp(ListSemanticModelsRsp source) {
        if (source.Models != null) {
            this.Models = new SemanticModelVO[source.Models.length];
            for (int i = 0; i < source.Models.length; i++) {
                this.Models[i] = new SemanticModelVO(source.Models[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.PageNumber != null) {
            this.PageNumber = new Long(source.PageNumber);
        }
        if (source.PageSize != null) {
            this.PageSize = new Long(source.PageSize);
        }
        if (source.PublishTotalCount != null) {
            this.PublishTotalCount = new Long(source.PublishTotalCount);
        }
        if (source.DisableTotalCount != null) {
            this.DisableTotalCount = new Long(source.DisableTotalCount);
        }
        if (source.TotalPageNumber != null) {
            this.TotalPageNumber = new Long(source.TotalPageNumber);
        }
        if (source.Items != null) {
            this.Items = new SemanticModelVO[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new SemanticModelVO(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "Models.", this.Models);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "PageNumber", this.PageNumber);
        this.setParamSimple(map, prefix + "PageSize", this.PageSize);
        this.setParamSimple(map, prefix + "PublishTotalCount", this.PublishTotalCount);
        this.setParamSimple(map, prefix + "DisableTotalCount", this.DisableTotalCount);
        this.setParamSimple(map, prefix + "TotalPageNumber", this.TotalPageNumber);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}


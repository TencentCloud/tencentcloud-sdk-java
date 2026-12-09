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

public class CloudFunctionProjectRequestCountData extends AbstractModel {

    /**
    * <p>站点大区：mainland、intl</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Site")
    @Expose
    private String Site;

    /**
    * <p>查询作用域</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Scope")
    @Expose
    private CloudFunctionProjectRequestCountScope Scope;

    /**
    * <p>对齐后的查询起始 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StartTime")
    @Expose
    private Long StartTime;

    /**
    * <p>对齐后的查询结束 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EndTime")
    @Expose
    private Long EndTime;

    /**
    * <p>按请求数倒序的项目列表，最多 1000 条</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Items")
    @Expose
    private CloudFunctionProjectRequestCountItem [] Items;

    /**
     * Get <p>站点大区：mainland、intl</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Site <p>站点大区：mainland、intl</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSite() {
        return this.Site;
    }

    /**
     * Set <p>站点大区：mainland、intl</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Site <p>站点大区：mainland、intl</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSite(String Site) {
        this.Site = Site;
    }

    /**
     * Get <p>查询作用域</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Scope <p>查询作用域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionProjectRequestCountScope getScope() {
        return this.Scope;
    }

    /**
     * Set <p>查询作用域</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Scope <p>查询作用域</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScope(CloudFunctionProjectRequestCountScope Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>对齐后的查询起始 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StartTime <p>对齐后的查询起始 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getStartTime() {
        return this.StartTime;
    }

    /**
     * Set <p>对齐后的查询起始 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param StartTime <p>对齐后的查询起始 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStartTime(Long StartTime) {
        this.StartTime = StartTime;
    }

    /**
     * Get <p>对齐后的查询结束 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EndTime <p>对齐后的查询结束 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEndTime() {
        return this.EndTime;
    }

    /**
     * Set <p>对齐后的查询结束 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EndTime <p>对齐后的查询结束 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEndTime(Long EndTime) {
        this.EndTime = EndTime;
    }

    /**
     * Get <p>按请求数倒序的项目列表，最多 1000 条</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Items <p>按请求数倒序的项目列表，最多 1000 条</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public CloudFunctionProjectRequestCountItem [] getItems() {
        return this.Items;
    }

    /**
     * Set <p>按请求数倒序的项目列表，最多 1000 条</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Items <p>按请求数倒序的项目列表，最多 1000 条</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setItems(CloudFunctionProjectRequestCountItem [] Items) {
        this.Items = Items;
    }

    public CloudFunctionProjectRequestCountData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionProjectRequestCountData(CloudFunctionProjectRequestCountData source) {
        if (source.Site != null) {
            this.Site = new String(source.Site);
        }
        if (source.Scope != null) {
            this.Scope = new CloudFunctionProjectRequestCountScope(source.Scope);
        }
        if (source.StartTime != null) {
            this.StartTime = new Long(source.StartTime);
        }
        if (source.EndTime != null) {
            this.EndTime = new Long(source.EndTime);
        }
        if (source.Items != null) {
            this.Items = new CloudFunctionProjectRequestCountItem[source.Items.length];
            for (int i = 0; i < source.Items.length; i++) {
                this.Items[i] = new CloudFunctionProjectRequestCountItem(source.Items[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Site", this.Site);
        this.setParamObj(map, prefix + "Scope.", this.Scope);
        this.setParamSimple(map, prefix + "StartTime", this.StartTime);
        this.setParamSimple(map, prefix + "EndTime", this.EndTime);
        this.setParamArrayObj(map, prefix + "Items.", this.Items);

    }
}


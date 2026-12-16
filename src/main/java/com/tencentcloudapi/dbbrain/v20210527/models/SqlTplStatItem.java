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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SqlTplStatItem extends AbstractModel {

    /**
    * <p>SQL模板。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlTpl")
    @Expose
    private String SqlTpl;

    /**
    * <p>SQL类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlType")
    @Expose
    private String SqlType;

    /**
    * <p>SQL示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SqlExample")
    @Expose
    private String SqlExample;

    /**
    * <p>Schema示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SchemaExample")
    @Expose
    private String SchemaExample;

    /**
    * <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Running")
    @Expose
    private Long Running;

    /**
    * <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeSum")
    @Expose
    private Long TimeSum;

    /**
    * <p>最大执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeMax")
    @Expose
    private Long TimeMax;

    /**
    * <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeAvg")
    @Expose
    private Long TimeAvg;

    /**
     * Get <p>SQL模板。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlTpl <p>SQL模板。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlTpl() {
        return this.SqlTpl;
    }

    /**
     * Set <p>SQL模板。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlTpl <p>SQL模板。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlTpl(String SqlTpl) {
        this.SqlTpl = SqlTpl;
    }

    /**
     * Get <p>SQL类型。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlType <p>SQL类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlType() {
        return this.SqlType;
    }

    /**
     * Set <p>SQL类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlType <p>SQL类型。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlType(String SqlType) {
        this.SqlType = SqlType;
    }

    /**
     * Get <p>SQL示例。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SqlExample <p>SQL示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSqlExample() {
        return this.SqlExample;
    }

    /**
     * Set <p>SQL示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SqlExample <p>SQL示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSqlExample(String SqlExample) {
        this.SqlExample = SqlExample;
    }

    /**
     * Get <p>Schema示例。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SchemaExample <p>Schema示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSchemaExample() {
        return this.SchemaExample;
    }

    /**
     * Set <p>Schema示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SchemaExample <p>Schema示例。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSchemaExample(String SchemaExample) {
        this.SchemaExample = SchemaExample;
    }

    /**
     * Get <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Count <p>总数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCount(Long Count) {
        this.Count = Count;
    }

    /**
     * Get <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getRunning() {
        return this.Running;
    }

    /**
     * Set <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Running <p>活跃数。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setRunning(Long Running) {
        this.Running = Running;
    }

    /**
     * Get <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeSum <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimeSum() {
        return this.TimeSum;
    }

    /**
     * Set <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeSum <p>总执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeSum(Long TimeSum) {
        this.TimeSum = TimeSum;
    }

    /**
     * Get <p>最大执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeMax <p>最大执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimeMax() {
        return this.TimeMax;
    }

    /**
     * Set <p>最大执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeMax <p>最大执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeMax(Long TimeMax) {
        this.TimeMax = TimeMax;
    }

    /**
     * Get <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeAvg <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTimeAvg() {
        return this.TimeAvg;
    }

    /**
     * Set <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeAvg <p>平均执行时间。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeAvg(Long TimeAvg) {
        this.TimeAvg = TimeAvg;
    }

    public SqlTplStatItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SqlTplStatItem(SqlTplStatItem source) {
        if (source.SqlTpl != null) {
            this.SqlTpl = new String(source.SqlTpl);
        }
        if (source.SqlType != null) {
            this.SqlType = new String(source.SqlType);
        }
        if (source.SqlExample != null) {
            this.SqlExample = new String(source.SqlExample);
        }
        if (source.SchemaExample != null) {
            this.SchemaExample = new String(source.SchemaExample);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.Running != null) {
            this.Running = new Long(source.Running);
        }
        if (source.TimeSum != null) {
            this.TimeSum = new Long(source.TimeSum);
        }
        if (source.TimeMax != null) {
            this.TimeMax = new Long(source.TimeMax);
        }
        if (source.TimeAvg != null) {
            this.TimeAvg = new Long(source.TimeAvg);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SqlTpl", this.SqlTpl);
        this.setParamSimple(map, prefix + "SqlType", this.SqlType);
        this.setParamSimple(map, prefix + "SqlExample", this.SqlExample);
        this.setParamSimple(map, prefix + "SchemaExample", this.SchemaExample);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "Running", this.Running);
        this.setParamSimple(map, prefix + "TimeSum", this.TimeSum);
        this.setParamSimple(map, prefix + "TimeMax", this.TimeMax);
        this.setParamSimple(map, prefix + "TimeAvg", this.TimeAvg);

    }
}


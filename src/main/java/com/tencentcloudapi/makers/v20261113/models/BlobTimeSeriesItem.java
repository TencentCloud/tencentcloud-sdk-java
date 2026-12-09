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

public class BlobTimeSeriesItem extends AbstractModel {

    /**
    * <p>时间桶标识</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TimeBucket")
    @Expose
    private String TimeBucket;

    /**
    * <p>简单操作（读）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SimpleOps")
    @Expose
    private Long SimpleOps;

    /**
    * <p>复杂操作（写）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ComplexOps")
    @Expose
    private Long ComplexOps;

    /**
    * <p>外网出流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("EgressBytes")
    @Expose
    private Long EgressBytes;

    /**
    * <p>入流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IngressBytes")
    @Expose
    private Long IngressBytes;

    /**
     * Get <p>时间桶标识</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TimeBucket <p>时间桶标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTimeBucket() {
        return this.TimeBucket;
    }

    /**
     * Set <p>时间桶标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param TimeBucket <p>时间桶标识</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTimeBucket(String TimeBucket) {
        this.TimeBucket = TimeBucket;
    }

    /**
     * Get <p>简单操作（读）次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SimpleOps <p>简单操作（读）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getSimpleOps() {
        return this.SimpleOps;
    }

    /**
     * Set <p>简单操作（读）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SimpleOps <p>简单操作（读）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSimpleOps(Long SimpleOps) {
        this.SimpleOps = SimpleOps;
    }

    /**
     * Get <p>复杂操作（写）次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ComplexOps <p>复杂操作（写）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getComplexOps() {
        return this.ComplexOps;
    }

    /**
     * Set <p>复杂操作（写）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ComplexOps <p>复杂操作（写）次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setComplexOps(Long ComplexOps) {
        this.ComplexOps = ComplexOps;
    }

    /**
     * Get <p>外网出流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return EgressBytes <p>外网出流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getEgressBytes() {
        return this.EgressBytes;
    }

    /**
     * Set <p>外网出流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param EgressBytes <p>外网出流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setEgressBytes(Long EgressBytes) {
        this.EgressBytes = EgressBytes;
    }

    /**
     * Get <p>入流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IngressBytes <p>入流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getIngressBytes() {
        return this.IngressBytes;
    }

    /**
     * Set <p>入流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param IngressBytes <p>入流量（字节）</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIngressBytes(Long IngressBytes) {
        this.IngressBytes = IngressBytes;
    }

    public BlobTimeSeriesItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public BlobTimeSeriesItem(BlobTimeSeriesItem source) {
        if (source.TimeBucket != null) {
            this.TimeBucket = new String(source.TimeBucket);
        }
        if (source.SimpleOps != null) {
            this.SimpleOps = new Long(source.SimpleOps);
        }
        if (source.ComplexOps != null) {
            this.ComplexOps = new Long(source.ComplexOps);
        }
        if (source.EgressBytes != null) {
            this.EgressBytes = new Long(source.EgressBytes);
        }
        if (source.IngressBytes != null) {
            this.IngressBytes = new Long(source.IngressBytes);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TimeBucket", this.TimeBucket);
        this.setParamSimple(map, prefix + "SimpleOps", this.SimpleOps);
        this.setParamSimple(map, prefix + "ComplexOps", this.ComplexOps);
        this.setParamSimple(map, prefix + "EgressBytes", this.EgressBytes);
        this.setParamSimple(map, prefix + "IngressBytes", this.IngressBytes);

    }
}


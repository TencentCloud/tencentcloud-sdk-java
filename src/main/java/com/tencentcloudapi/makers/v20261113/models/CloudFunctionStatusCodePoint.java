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

public class CloudFunctionStatusCodePoint extends AbstractModel {

    /**
    * <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Ts")
    @Expose
    private Long Ts;

    /**
    * <p>2xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Code2xx")
    @Expose
    private Long Code2xx;

    /**
    * <p>3xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Code3xx")
    @Expose
    private Long Code3xx;

    /**
    * <p>4xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Code4xx")
    @Expose
    private Long Code4xx;

    /**
    * <p>5xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Code5xx")
    @Expose
    private Long Code5xx;

    /**
     * Get <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Ts <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getTs() {
        return this.Ts;
    }

    /**
     * Set <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Ts <p>桶起点 UTC 毫秒时间戳</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTs(Long Ts) {
        this.Ts = Ts;
    }

    /**
     * Get <p>2xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Code2xx <p>2xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCode2xx() {
        return this.Code2xx;
    }

    /**
     * Set <p>2xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Code2xx <p>2xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCode2xx(Long Code2xx) {
        this.Code2xx = Code2xx;
    }

    /**
     * Get <p>3xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Code3xx <p>3xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCode3xx() {
        return this.Code3xx;
    }

    /**
     * Set <p>3xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Code3xx <p>3xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCode3xx(Long Code3xx) {
        this.Code3xx = Code3xx;
    }

    /**
     * Get <p>4xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Code4xx <p>4xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCode4xx() {
        return this.Code4xx;
    }

    /**
     * Set <p>4xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Code4xx <p>4xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCode4xx(Long Code4xx) {
        this.Code4xx = Code4xx;
    }

    /**
     * Get <p>5xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Code5xx <p>5xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getCode5xx() {
        return this.Code5xx;
    }

    /**
     * Set <p>5xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Code5xx <p>5xx 次数</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCode5xx(Long Code5xx) {
        this.Code5xx = Code5xx;
    }

    public CloudFunctionStatusCodePoint() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CloudFunctionStatusCodePoint(CloudFunctionStatusCodePoint source) {
        if (source.Ts != null) {
            this.Ts = new Long(source.Ts);
        }
        if (source.Code2xx != null) {
            this.Code2xx = new Long(source.Code2xx);
        }
        if (source.Code3xx != null) {
            this.Code3xx = new Long(source.Code3xx);
        }
        if (source.Code4xx != null) {
            this.Code4xx = new Long(source.Code4xx);
        }
        if (source.Code5xx != null) {
            this.Code5xx = new Long(source.Code5xx);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Ts", this.Ts);
        this.setParamSimple(map, prefix + "Code2xx", this.Code2xx);
        this.setParamSimple(map, prefix + "Code3xx", this.Code3xx);
        this.setParamSimple(map, prefix + "Code4xx", this.Code4xx);
        this.setParamSimple(map, prefix + "Code5xx", this.Code5xx);

    }
}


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

public class DescribeKVRecordResponse extends AbstractModel {

    /**
    * <p>键存在时为 true；仅在已确认该键不存在时为 false</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Found")
    @Expose
    private Boolean Found;

    /**
    * <p>键存在时为文本，空文本也算命中；仅在已确认缺键时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>键存在时为 true；仅在已确认该键不存在时为 false</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Found <p>键存在时为 true；仅在已确认该键不存在时为 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getFound() {
        return this.Found;
    }

    /**
     * Set <p>键存在时为 true；仅在已确认该键不存在时为 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Found <p>键存在时为 true；仅在已确认该键不存在时为 false</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFound(Boolean Found) {
        this.Found = Found;
    }

    /**
     * Get <p>键存在时为文本，空文本也算命中；仅在已确认缺键时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Value <p>键存在时为文本，空文本也算命中；仅在已确认缺键时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>键存在时为文本，空文本也算命中；仅在已确认缺键时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Value <p>键存在时为文本，空文本也算命中；仅在已确认缺键时为 null</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public DescribeKVRecordResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeKVRecordResponse(DescribeKVRecordResponse source) {
        if (source.Found != null) {
            this.Found = new Boolean(source.Found);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Found", this.Found);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


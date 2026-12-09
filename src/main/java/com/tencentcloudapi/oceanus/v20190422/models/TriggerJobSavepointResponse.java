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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class TriggerJobSavepointResponse extends AbstractModel {

    /**
    * <p>是否成功</p>
    */
    @SerializedName("SavepointTrigger")
    @Expose
    private Boolean SavepointTrigger;

    /**
    * <p>错误消息</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ErrorMsg")
    @Expose
    private String ErrorMsg;

    /**
    * <p>快照路径</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FinalSavepointPath")
    @Expose
    private String FinalSavepointPath;

    /**
    * <p>快照 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("SavepointId")
    @Expose
    private String SavepointId;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>是否成功</p> 
     * @return SavepointTrigger <p>是否成功</p>
     */
    public Boolean getSavepointTrigger() {
        return this.SavepointTrigger;
    }

    /**
     * Set <p>是否成功</p>
     * @param SavepointTrigger <p>是否成功</p>
     */
    public void setSavepointTrigger(Boolean SavepointTrigger) {
        this.SavepointTrigger = SavepointTrigger;
    }

    /**
     * Get <p>错误消息</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ErrorMsg <p>错误消息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getErrorMsg() {
        return this.ErrorMsg;
    }

    /**
     * Set <p>错误消息</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ErrorMsg <p>错误消息</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setErrorMsg(String ErrorMsg) {
        this.ErrorMsg = ErrorMsg;
    }

    /**
     * Get <p>快照路径</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FinalSavepointPath <p>快照路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFinalSavepointPath() {
        return this.FinalSavepointPath;
    }

    /**
     * Set <p>快照路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param FinalSavepointPath <p>快照路径</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFinalSavepointPath(String FinalSavepointPath) {
        this.FinalSavepointPath = FinalSavepointPath;
    }

    /**
     * Get <p>快照 ID</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return SavepointId <p>快照 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getSavepointId() {
        return this.SavepointId;
    }

    /**
     * Set <p>快照 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param SavepointId <p>快照 ID</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setSavepointId(String SavepointId) {
        this.SavepointId = SavepointId;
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

    public TriggerJobSavepointResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public TriggerJobSavepointResponse(TriggerJobSavepointResponse source) {
        if (source.SavepointTrigger != null) {
            this.SavepointTrigger = new Boolean(source.SavepointTrigger);
        }
        if (source.ErrorMsg != null) {
            this.ErrorMsg = new String(source.ErrorMsg);
        }
        if (source.FinalSavepointPath != null) {
            this.FinalSavepointPath = new String(source.FinalSavepointPath);
        }
        if (source.SavepointId != null) {
            this.SavepointId = new String(source.SavepointId);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SavepointTrigger", this.SavepointTrigger);
        this.setParamSimple(map, prefix + "ErrorMsg", this.ErrorMsg);
        this.setParamSimple(map, prefix + "FinalSavepointPath", this.FinalSavepointPath);
        this.setParamSimple(map, prefix + "SavepointId", this.SavepointId);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


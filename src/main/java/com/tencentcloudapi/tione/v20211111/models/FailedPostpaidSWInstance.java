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

public class FailedPostpaidSWInstance extends AbstractModel {

    /**
    * CVM节点ID
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("CVMInstanceId")
    @Expose
    private String CVMInstanceId;

    /**
    * 纳管失败原因
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("FailedErrorMessage")
    @Expose
    private String FailedErrorMessage;

    /**
     * Get CVM节点ID
注意：此字段可能返回 null，表示取不到有效值。 
     * @return CVMInstanceId CVM节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getCVMInstanceId() {
        return this.CVMInstanceId;
    }

    /**
     * Set CVM节点ID
注意：此字段可能返回 null，表示取不到有效值。
     * @param CVMInstanceId CVM节点ID
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setCVMInstanceId(String CVMInstanceId) {
        this.CVMInstanceId = CVMInstanceId;
    }

    /**
     * Get 纳管失败原因
注意：此字段可能返回 null，表示取不到有效值。 
     * @return FailedErrorMessage 纳管失败原因
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getFailedErrorMessage() {
        return this.FailedErrorMessage;
    }

    /**
     * Set 纳管失败原因
注意：此字段可能返回 null，表示取不到有效值。
     * @param FailedErrorMessage 纳管失败原因
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setFailedErrorMessage(String FailedErrorMessage) {
        this.FailedErrorMessage = FailedErrorMessage;
    }

    public FailedPostpaidSWInstance() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FailedPostpaidSWInstance(FailedPostpaidSWInstance source) {
        if (source.CVMInstanceId != null) {
            this.CVMInstanceId = new String(source.CVMInstanceId);
        }
        if (source.FailedErrorMessage != null) {
            this.FailedErrorMessage = new String(source.FailedErrorMessage);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CVMInstanceId", this.CVMInstanceId);
        this.setParamSimple(map, prefix + "FailedErrorMessage", this.FailedErrorMessage);

    }
}


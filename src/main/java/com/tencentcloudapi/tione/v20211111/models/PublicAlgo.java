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

public class PublicAlgo extends AbstractModel {

    /**
    * Llama3 系列模型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("GroupName")
    @Expose
    private String GroupName;

    /**
    * llama_3_8b_chat-v1
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublicAlgoVersionId")
    @Expose
    private String PublicAlgoVersionId;

    /**
    * v1
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Version")
    @Expose
    private String Version;

    /**
    * llama_3_8b_chat
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PublicAlgoGroupId")
    @Expose
    private String PublicAlgoGroupId;

    /**
     * Get Llama3 系列模型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return GroupName Llama3 系列模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getGroupName() {
        return this.GroupName;
    }

    /**
     * Set Llama3 系列模型
注意：此字段可能返回 null，表示取不到有效值。
     * @param GroupName Llama3 系列模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setGroupName(String GroupName) {
        this.GroupName = GroupName;
    }

    /**
     * Get llama_3_8b_chat-v1
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublicAlgoVersionId llama_3_8b_chat-v1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublicAlgoVersionId() {
        return this.PublicAlgoVersionId;
    }

    /**
     * Set llama_3_8b_chat-v1
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublicAlgoVersionId llama_3_8b_chat-v1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublicAlgoVersionId(String PublicAlgoVersionId) {
        this.PublicAlgoVersionId = PublicAlgoVersionId;
    }

    /**
     * Get v1
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Version v1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getVersion() {
        return this.Version;
    }

    /**
     * Set v1
注意：此字段可能返回 null，表示取不到有效值。
     * @param Version v1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setVersion(String Version) {
        this.Version = Version;
    }

    /**
     * Get llama_3_8b_chat
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PublicAlgoGroupId llama_3_8b_chat
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPublicAlgoGroupId() {
        return this.PublicAlgoGroupId;
    }

    /**
     * Set llama_3_8b_chat
注意：此字段可能返回 null，表示取不到有效值。
     * @param PublicAlgoGroupId llama_3_8b_chat
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPublicAlgoGroupId(String PublicAlgoGroupId) {
        this.PublicAlgoGroupId = PublicAlgoGroupId;
    }

    public PublicAlgo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public PublicAlgo(PublicAlgo source) {
        if (source.GroupName != null) {
            this.GroupName = new String(source.GroupName);
        }
        if (source.PublicAlgoVersionId != null) {
            this.PublicAlgoVersionId = new String(source.PublicAlgoVersionId);
        }
        if (source.Version != null) {
            this.Version = new String(source.Version);
        }
        if (source.PublicAlgoGroupId != null) {
            this.PublicAlgoGroupId = new String(source.PublicAlgoGroupId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "GroupName", this.GroupName);
        this.setParamSimple(map, prefix + "PublicAlgoVersionId", this.PublicAlgoVersionId);
        this.setParamSimple(map, prefix + "Version", this.Version);
        this.setParamSimple(map, prefix + "PublicAlgoGroupId", this.PublicAlgoGroupId);

    }
}


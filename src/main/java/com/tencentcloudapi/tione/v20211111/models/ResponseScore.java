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

public class ResponseScore extends AbstractModel {

    /**
    * model 1
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * 回答
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Response")
    @Expose
    private String Response;

    /**
    * 是否打分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("IsScored")
    @Expose
    private Boolean IsScored;

    /**
    * 打分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Score")
    @Expose
    private Float Score;

    /**
     * Get model 1
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Key model 1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set model 1
注意：此字段可能返回 null，表示取不到有效值。
     * @param Key model 1
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get 回答
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Response 回答
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getResponse() {
        return this.Response;
    }

    /**
     * Set 回答
注意：此字段可能返回 null，表示取不到有效值。
     * @param Response 回答
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResponse(String Response) {
        this.Response = Response;
    }

    /**
     * Get 是否打分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return IsScored 是否打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Boolean getIsScored() {
        return this.IsScored;
    }

    /**
     * Set 是否打分
注意：此字段可能返回 null，表示取不到有效值。
     * @param IsScored 是否打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setIsScored(Boolean IsScored) {
        this.IsScored = IsScored;
    }

    /**
     * Get 打分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Score 打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Float getScore() {
        return this.Score;
    }

    /**
     * Set 打分
注意：此字段可能返回 null，表示取不到有效值。
     * @param Score 打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setScore(Float Score) {
        this.Score = Score;
    }

    public ResponseScore() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ResponseScore(ResponseScore source) {
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Response != null) {
            this.Response = new String(source.Response);
        }
        if (source.IsScored != null) {
            this.IsScored = new Boolean(source.IsScored);
        }
        if (source.Score != null) {
            this.Score = new Float(source.Score);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Response", this.Response);
        this.setParamSimple(map, prefix + "IsScored", this.IsScored);
        this.setParamSimple(map, prefix + "Score", this.Score);

    }
}


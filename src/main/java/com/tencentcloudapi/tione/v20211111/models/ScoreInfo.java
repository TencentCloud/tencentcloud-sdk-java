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

public class ScoreInfo extends AbstractModel {

    /**
    * 评测集的提示
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Prompt")
    @Expose
    private String Prompt;

    /**
    * 评测集的标准响应
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("StandardResponse")
    @Expose
    private String StandardResponse;

    /**
    * 打分
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ResponseScores")
    @Expose
    private ResponseScore [] ResponseScores;

    /**
     * Get 评测集的提示
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Prompt 评测集的提示
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPrompt() {
        return this.Prompt;
    }

    /**
     * Set 评测集的提示
注意：此字段可能返回 null，表示取不到有效值。
     * @param Prompt 评测集的提示
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPrompt(String Prompt) {
        this.Prompt = Prompt;
    }

    /**
     * Get 评测集的标准响应
注意：此字段可能返回 null，表示取不到有效值。 
     * @return StandardResponse 评测集的标准响应
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getStandardResponse() {
        return this.StandardResponse;
    }

    /**
     * Set 评测集的标准响应
注意：此字段可能返回 null，表示取不到有效值。
     * @param StandardResponse 评测集的标准响应
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStandardResponse(String StandardResponse) {
        this.StandardResponse = StandardResponse;
    }

    /**
     * Get 打分
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ResponseScores 打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ResponseScore [] getResponseScores() {
        return this.ResponseScores;
    }

    /**
     * Set 打分
注意：此字段可能返回 null，表示取不到有效值。
     * @param ResponseScores 打分
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setResponseScores(ResponseScore [] ResponseScores) {
        this.ResponseScores = ResponseScores;
    }

    public ScoreInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ScoreInfo(ScoreInfo source) {
        if (source.Prompt != null) {
            this.Prompt = new String(source.Prompt);
        }
        if (source.StandardResponse != null) {
            this.StandardResponse = new String(source.StandardResponse);
        }
        if (source.ResponseScores != null) {
            this.ResponseScores = new ResponseScore[source.ResponseScores.length];
            for (int i = 0; i < source.ResponseScores.length; i++) {
                this.ResponseScores[i] = new ResponseScore(source.ResponseScores[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Prompt", this.Prompt);
        this.setParamSimple(map, prefix + "StandardResponse", this.StandardResponse);
        this.setParamArrayObj(map, prefix + "ResponseScores.", this.ResponseScores);

    }
}


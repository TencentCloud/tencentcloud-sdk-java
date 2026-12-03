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
package com.tencentcloudapi.ocr.v20181119.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class QuestionConfig extends AbstractModel {

    /**
    * 是否输出每道题的知识点。默认为 false。
    */
    @SerializedName("KnowledgePoints")
    @Expose
    private Boolean KnowledgePoints;

    /**
    * 是否输出每道题的正确答案。默认为 false。
    */
    @SerializedName("TrueAnswer")
    @Expose
    private Boolean TrueAnswer;

    /**
    * 是否启用步骤级批改。默认为 false。
    */
    @SerializedName("StepCorrection")
    @Expose
    private Boolean StepCorrection;

    /**
    * 是否输出子题题干与子题插图坐标。默认为 false。
    */
    @SerializedName("OutputSubQuestionsAndCoords")
    @Expose
    private Boolean OutputSubQuestionsAndCoords;

    /**
    * 是否关闭答案解析输出。默认为 false。
    */
    @SerializedName("DisableAnswerAnalysis")
    @Expose
    private Boolean DisableAnswerAnalysis;

    /**
    * 是否启用坐标精调。默认为 false。
    */
    @SerializedName("UseCoordAssist")
    @Expose
    private Boolean UseCoordAssist;

    /**
     * Get 是否输出每道题的知识点。默认为 false。 
     * @return KnowledgePoints 是否输出每道题的知识点。默认为 false。
     */
    public Boolean getKnowledgePoints() {
        return this.KnowledgePoints;
    }

    /**
     * Set 是否输出每道题的知识点。默认为 false。
     * @param KnowledgePoints 是否输出每道题的知识点。默认为 false。
     */
    public void setKnowledgePoints(Boolean KnowledgePoints) {
        this.KnowledgePoints = KnowledgePoints;
    }

    /**
     * Get 是否输出每道题的正确答案。默认为 false。 
     * @return TrueAnswer 是否输出每道题的正确答案。默认为 false。
     */
    public Boolean getTrueAnswer() {
        return this.TrueAnswer;
    }

    /**
     * Set 是否输出每道题的正确答案。默认为 false。
     * @param TrueAnswer 是否输出每道题的正确答案。默认为 false。
     */
    public void setTrueAnswer(Boolean TrueAnswer) {
        this.TrueAnswer = TrueAnswer;
    }

    /**
     * Get 是否启用步骤级批改。默认为 false。 
     * @return StepCorrection 是否启用步骤级批改。默认为 false。
     */
    public Boolean getStepCorrection() {
        return this.StepCorrection;
    }

    /**
     * Set 是否启用步骤级批改。默认为 false。
     * @param StepCorrection 是否启用步骤级批改。默认为 false。
     */
    public void setStepCorrection(Boolean StepCorrection) {
        this.StepCorrection = StepCorrection;
    }

    /**
     * Get 是否输出子题题干与子题插图坐标。默认为 false。 
     * @return OutputSubQuestionsAndCoords 是否输出子题题干与子题插图坐标。默认为 false。
     */
    public Boolean getOutputSubQuestionsAndCoords() {
        return this.OutputSubQuestionsAndCoords;
    }

    /**
     * Set 是否输出子题题干与子题插图坐标。默认为 false。
     * @param OutputSubQuestionsAndCoords 是否输出子题题干与子题插图坐标。默认为 false。
     */
    public void setOutputSubQuestionsAndCoords(Boolean OutputSubQuestionsAndCoords) {
        this.OutputSubQuestionsAndCoords = OutputSubQuestionsAndCoords;
    }

    /**
     * Get 是否关闭答案解析输出。默认为 false。 
     * @return DisableAnswerAnalysis 是否关闭答案解析输出。默认为 false。
     */
    public Boolean getDisableAnswerAnalysis() {
        return this.DisableAnswerAnalysis;
    }

    /**
     * Set 是否关闭答案解析输出。默认为 false。
     * @param DisableAnswerAnalysis 是否关闭答案解析输出。默认为 false。
     */
    public void setDisableAnswerAnalysis(Boolean DisableAnswerAnalysis) {
        this.DisableAnswerAnalysis = DisableAnswerAnalysis;
    }

    /**
     * Get 是否启用坐标精调。默认为 false。 
     * @return UseCoordAssist 是否启用坐标精调。默认为 false。
     */
    public Boolean getUseCoordAssist() {
        return this.UseCoordAssist;
    }

    /**
     * Set 是否启用坐标精调。默认为 false。
     * @param UseCoordAssist 是否启用坐标精调。默认为 false。
     */
    public void setUseCoordAssist(Boolean UseCoordAssist) {
        this.UseCoordAssist = UseCoordAssist;
    }

    public QuestionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public QuestionConfig(QuestionConfig source) {
        if (source.KnowledgePoints != null) {
            this.KnowledgePoints = new Boolean(source.KnowledgePoints);
        }
        if (source.TrueAnswer != null) {
            this.TrueAnswer = new Boolean(source.TrueAnswer);
        }
        if (source.StepCorrection != null) {
            this.StepCorrection = new Boolean(source.StepCorrection);
        }
        if (source.OutputSubQuestionsAndCoords != null) {
            this.OutputSubQuestionsAndCoords = new Boolean(source.OutputSubQuestionsAndCoords);
        }
        if (source.DisableAnswerAnalysis != null) {
            this.DisableAnswerAnalysis = new Boolean(source.DisableAnswerAnalysis);
        }
        if (source.UseCoordAssist != null) {
            this.UseCoordAssist = new Boolean(source.UseCoordAssist);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "KnowledgePoints", this.KnowledgePoints);
        this.setParamSimple(map, prefix + "TrueAnswer", this.TrueAnswer);
        this.setParamSimple(map, prefix + "StepCorrection", this.StepCorrection);
        this.setParamSimple(map, prefix + "OutputSubQuestionsAndCoords", this.OutputSubQuestionsAndCoords);
        this.setParamSimple(map, prefix + "DisableAnswerAnalysis", this.DisableAnswerAnalysis);
        this.setParamSimple(map, prefix + "UseCoordAssist", this.UseCoordAssist);

    }
}


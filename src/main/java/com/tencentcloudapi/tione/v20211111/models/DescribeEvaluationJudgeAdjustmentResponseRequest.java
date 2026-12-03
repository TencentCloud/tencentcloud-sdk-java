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

public class DescribeEvaluationJudgeAdjustmentResponseRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 调试推理待评测模型配置详情
    */
    @SerializedName("Model")
    @Expose
    private EvalModel Model;

    /**
    * 调试推理数据
    */
    @SerializedName("Data")
    @Expose
    private String [] Data;

    /**
    * 数据集详情
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
     * Get <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p> 
     * @return TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public String getTiProjectId() {
        return this.TiProjectId;
    }

    /**
     * Set <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     * @param TiProjectId <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
     */
    public void setTiProjectId(String TiProjectId) {
        this.TiProjectId = TiProjectId;
    }

    /**
     * Get 调试推理待评测模型配置详情 
     * @return Model 调试推理待评测模型配置详情
     */
    public EvalModel getModel() {
        return this.Model;
    }

    /**
     * Set 调试推理待评测模型配置详情
     * @param Model 调试推理待评测模型配置详情
     */
    public void setModel(EvalModel Model) {
        this.Model = Model;
    }

    /**
     * Get 调试推理数据 
     * @return Data 调试推理数据
     */
    public String [] getData() {
        return this.Data;
    }

    /**
     * Set 调试推理数据
     * @param Data 调试推理数据
     */
    public void setData(String [] Data) {
        this.Data = Data;
    }

    /**
     * Get 数据集详情 
     * @return Dataset 数据集详情
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set 数据集详情
     * @param Dataset 数据集详情
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    public DescribeEvaluationJudgeAdjustmentResponseRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationJudgeAdjustmentResponseRequest(DescribeEvaluationJudgeAdjustmentResponseRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.Model != null) {
            this.Model = new EvalModel(source.Model);
        }
        if (source.Data != null) {
            this.Data = new String[source.Data.length];
            for (int i = 0; i < source.Data.length; i++) {
                this.Data[i] = new String(source.Data[i]);
            }
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamObj(map, prefix + "Model.", this.Model);
        this.setParamArraySimple(map, prefix + "Data.", this.Data);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);

    }
}


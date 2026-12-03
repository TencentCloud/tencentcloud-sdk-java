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

public class WarmupDataset extends AbstractModel {

    /**
    * 预热数据来源，`INPUT` 使用 Dataset 字段，`EVALUATION_SET` 使用 EvaluationSet 字段，`RANDOM` 使用随机数据
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
    * 预热数据集输入，Source 为 `INPUT` 时填写
    */
    @SerializedName("Dataset")
    @Expose
    private SimpleCFSConfig Dataset;

    /**
    * 预热使用的评测项，Source 为 `EVALUATION_SET` 时填写
    */
    @SerializedName("EvaluationSet")
    @Expose
    private EvaluationSet EvaluationSet;

    /**
     * Get 预热数据来源，`INPUT` 使用 Dataset 字段，`EVALUATION_SET` 使用 EvaluationSet 字段，`RANDOM` 使用随机数据 
     * @return Source 预热数据来源，`INPUT` 使用 Dataset 字段，`EVALUATION_SET` 使用 EvaluationSet 字段，`RANDOM` 使用随机数据
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set 预热数据来源，`INPUT` 使用 Dataset 字段，`EVALUATION_SET` 使用 EvaluationSet 字段，`RANDOM` 使用随机数据
     * @param Source 预热数据来源，`INPUT` 使用 Dataset 字段，`EVALUATION_SET` 使用 EvaluationSet 字段，`RANDOM` 使用随机数据
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    /**
     * Get 预热数据集输入，Source 为 `INPUT` 时填写 
     * @return Dataset 预热数据集输入，Source 为 `INPUT` 时填写
     */
    public SimpleCFSConfig getDataset() {
        return this.Dataset;
    }

    /**
     * Set 预热数据集输入，Source 为 `INPUT` 时填写
     * @param Dataset 预热数据集输入，Source 为 `INPUT` 时填写
     */
    public void setDataset(SimpleCFSConfig Dataset) {
        this.Dataset = Dataset;
    }

    /**
     * Get 预热使用的评测项，Source 为 `EVALUATION_SET` 时填写 
     * @return EvaluationSet 预热使用的评测项，Source 为 `EVALUATION_SET` 时填写
     */
    public EvaluationSet getEvaluationSet() {
        return this.EvaluationSet;
    }

    /**
     * Set 预热使用的评测项，Source 为 `EVALUATION_SET` 时填写
     * @param EvaluationSet 预热使用的评测项，Source 为 `EVALUATION_SET` 时填写
     */
    public void setEvaluationSet(EvaluationSet EvaluationSet) {
        this.EvaluationSet = EvaluationSet;
    }

    public WarmupDataset() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WarmupDataset(WarmupDataset source) {
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
        if (source.Dataset != null) {
            this.Dataset = new SimpleCFSConfig(source.Dataset);
        }
        if (source.EvaluationSet != null) {
            this.EvaluationSet = new EvaluationSet(source.EvaluationSet);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Source", this.Source);
        this.setParamObj(map, prefix + "Dataset.", this.Dataset);
        this.setParamObj(map, prefix + "EvaluationSet.", this.EvaluationSet);

    }
}


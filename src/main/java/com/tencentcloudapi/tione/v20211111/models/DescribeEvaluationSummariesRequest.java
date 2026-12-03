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

public class DescribeEvaluationSummariesRequest extends AbstractModel {

    /**
    * <p>TI工作空间ID</p><p>使用非默认空间必须填写工作空间ID，使用默认空间无需填写工作空间ID。</p>
    */
    @SerializedName("TiProjectId")
    @Expose
    private String TiProjectId;

    /**
    * 训练ID
    */
    @SerializedName("TrainTaskId")
    @Expose
    private String TrainTaskId;

    /**
    * 训练实例ID
    */
    @SerializedName("TrainInstanceId")
    @Expose
    private String TrainInstanceId;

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
     * Get 训练ID 
     * @return TrainTaskId 训练ID
     */
    public String getTrainTaskId() {
        return this.TrainTaskId;
    }

    /**
     * Set 训练ID
     * @param TrainTaskId 训练ID
     */
    public void setTrainTaskId(String TrainTaskId) {
        this.TrainTaskId = TrainTaskId;
    }

    /**
     * Get 训练实例ID 
     * @return TrainInstanceId 训练实例ID
     */
    public String getTrainInstanceId() {
        return this.TrainInstanceId;
    }

    /**
     * Set 训练实例ID
     * @param TrainInstanceId 训练实例ID
     */
    public void setTrainInstanceId(String TrainInstanceId) {
        this.TrainInstanceId = TrainInstanceId;
    }

    public DescribeEvaluationSummariesRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeEvaluationSummariesRequest(DescribeEvaluationSummariesRequest source) {
        if (source.TiProjectId != null) {
            this.TiProjectId = new String(source.TiProjectId);
        }
        if (source.TrainTaskId != null) {
            this.TrainTaskId = new String(source.TrainTaskId);
        }
        if (source.TrainInstanceId != null) {
            this.TrainInstanceId = new String(source.TrainInstanceId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TiProjectId", this.TiProjectId);
        this.setParamSimple(map, prefix + "TrainTaskId", this.TrainTaskId);
        this.setParamSimple(map, prefix + "TrainInstanceId", this.TrainInstanceId);

    }
}


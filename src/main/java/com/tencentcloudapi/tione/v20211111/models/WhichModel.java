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

public class WhichModel extends AbstractModel {

    /**
    * 指定选的这个模型是哪个任务评测的
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("TaskId")
    @Expose
    private String TaskId;

    /**
    * 指定选的这个模型是这个任务评测的第几个模型
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ModelIndex")
    @Expose
    private Long ModelIndex;

    /**
     * Get 指定选的这个模型是哪个任务评测的
注意：此字段可能返回 null，表示取不到有效值。 
     * @return TaskId 指定选的这个模型是哪个任务评测的
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getTaskId() {
        return this.TaskId;
    }

    /**
     * Set 指定选的这个模型是哪个任务评测的
注意：此字段可能返回 null，表示取不到有效值。
     * @param TaskId 指定选的这个模型是哪个任务评测的
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setTaskId(String TaskId) {
        this.TaskId = TaskId;
    }

    /**
     * Get 指定选的这个模型是这个任务评测的第几个模型
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ModelIndex 指定选的这个模型是这个任务评测的第几个模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getModelIndex() {
        return this.ModelIndex;
    }

    /**
     * Set 指定选的这个模型是这个任务评测的第几个模型
注意：此字段可能返回 null，表示取不到有效值。
     * @param ModelIndex 指定选的这个模型是这个任务评测的第几个模型
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setModelIndex(Long ModelIndex) {
        this.ModelIndex = ModelIndex;
    }

    public WhichModel() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public WhichModel(WhichModel source) {
        if (source.TaskId != null) {
            this.TaskId = new String(source.TaskId);
        }
        if (source.ModelIndex != null) {
            this.ModelIndex = new Long(source.ModelIndex);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TaskId", this.TaskId);
        this.setParamSimple(map, prefix + "ModelIndex", this.ModelIndex);

    }
}


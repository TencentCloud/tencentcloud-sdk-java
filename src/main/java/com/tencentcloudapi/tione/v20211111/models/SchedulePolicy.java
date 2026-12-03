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

public class SchedulePolicy extends AbstractModel {

    /**
    * <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("PriorityClass")
    @Expose
    private String PriorityClass;

    /**
    * <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("BackOffLimit")
    @Expose
    private Long BackOffLimit;

    /**
     * Get <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return PriorityClass <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public String getPriorityClass() {
        return this.PriorityClass;
    }

    /**
     * Set <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param PriorityClass <p>任务优先级，取值 p0~p9，p0 最高、p9 最低</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setPriorityClass(String PriorityClass) {
        this.PriorityClass = PriorityClass;
    }

    /**
     * Get <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return BackOffLimit <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public Long getBackOffLimit() {
        return this.BackOffLimit;
    }

    /**
     * Set <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param BackOffLimit <p>异常重启次数</p><p>取值范围：[0, 100]</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setBackOffLimit(Long BackOffLimit) {
        this.BackOffLimit = BackOffLimit;
    }

    public SchedulePolicy() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SchedulePolicy(SchedulePolicy source) {
        if (source.PriorityClass != null) {
            this.PriorityClass = new String(source.PriorityClass);
        }
        if (source.BackOffLimit != null) {
            this.BackOffLimit = new Long(source.BackOffLimit);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "PriorityClass", this.PriorityClass);
        this.setParamSimple(map, prefix + "BackOffLimit", this.BackOffLimit);

    }
}


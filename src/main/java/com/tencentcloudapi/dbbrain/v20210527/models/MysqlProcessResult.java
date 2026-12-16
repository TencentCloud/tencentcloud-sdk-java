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
package com.tencentcloudapi.dbbrain.v20210527.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class MysqlProcessResult extends AbstractModel {

    /**
    * <p>实时线程列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProcessList")
    @Expose
    private MySqlProcessItem [] ProcessList;

    /**
    * <p>SQL 会话统计信息。仅当请求参数中包含 StatDimensions 时可能返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("Statistics")
    @Expose
    private ProcessStatisticInfo [] Statistics;

    /**
    * <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProcessStatistics")
    @Expose
    private ProcessStatistics ProcessStatistics;

    /**
     * Get <p>实时线程列表。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProcessList <p>实时线程列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public MySqlProcessItem [] getProcessList() {
        return this.ProcessList;
    }

    /**
     * Set <p>实时线程列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProcessList <p>实时线程列表。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProcessList(MySqlProcessItem [] ProcessList) {
        this.ProcessList = ProcessList;
    }

    /**
     * Get <p>SQL 会话统计信息。仅当请求参数中包含 StatDimensions 时可能返回。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return Statistics <p>SQL 会话统计信息。仅当请求参数中包含 StatDimensions 时可能返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ProcessStatisticInfo [] getStatistics() {
        return this.Statistics;
    }

    /**
     * Set <p>SQL 会话统计信息。仅当请求参数中包含 StatDimensions 时可能返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param Statistics <p>SQL 会话统计信息。仅当请求参数中包含 StatDimensions 时可能返回。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setStatistics(ProcessStatisticInfo [] Statistics) {
        this.Statistics = Statistics;
    }

    /**
     * Get <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProcessStatistics <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public ProcessStatistics getProcessStatistics() {
        return this.ProcessStatistics;
    }

    /**
     * Set <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProcessStatistics <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProcessStatistics(ProcessStatistics ProcessStatistics) {
        this.ProcessStatistics = ProcessStatistics;
    }

    public MysqlProcessResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MysqlProcessResult(MysqlProcessResult source) {
        if (source.ProcessList != null) {
            this.ProcessList = new MySqlProcessItem[source.ProcessList.length];
            for (int i = 0; i < source.ProcessList.length; i++) {
                this.ProcessList[i] = new MySqlProcessItem(source.ProcessList[i]);
            }
        }
        if (source.Statistics != null) {
            this.Statistics = new ProcessStatisticInfo[source.Statistics.length];
            for (int i = 0; i < source.Statistics.length; i++) {
                this.Statistics[i] = new ProcessStatisticInfo(source.Statistics[i]);
            }
        }
        if (source.ProcessStatistics != null) {
            this.ProcessStatistics = new ProcessStatistics(source.ProcessStatistics);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "ProcessList.", this.ProcessList);
        this.setParamArrayObj(map, prefix + "Statistics.", this.Statistics);
        this.setParamObj(map, prefix + "ProcessStatistics.", this.ProcessStatistics);

    }
}


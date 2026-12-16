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

public class SqlServerProcessResult extends AbstractModel {

    /**
    * <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProcessList")
    @Expose
    private SqlServerProcessList ProcessList;

    /**
    * <p>会话统计信息（仅在请求中 Statistics=true 时返回）。</p>
注意：此字段可能返回 null，表示取不到有效值。
    */
    @SerializedName("ProcessStatistics")
    @Expose
    private ProcessStatistics ProcessStatistics;

    /**
     * Get <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。 
     * @return ProcessList <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public SqlServerProcessList getProcessList() {
        return this.ProcessList;
    }

    /**
     * Set <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     * @param ProcessList <p>会话列表数据。</p>
注意：此字段可能返回 null，表示取不到有效值。
     */
    public void setProcessList(SqlServerProcessList ProcessList) {
        this.ProcessList = ProcessList;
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

    public SqlServerProcessResult() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SqlServerProcessResult(SqlServerProcessResult source) {
        if (source.ProcessList != null) {
            this.ProcessList = new SqlServerProcessList(source.ProcessList);
        }
        if (source.ProcessStatistics != null) {
            this.ProcessStatistics = new ProcessStatistics(source.ProcessStatistics);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "ProcessList.", this.ProcessList);
        this.setParamObj(map, prefix + "ProcessStatistics.", this.ProcessStatistics);

    }
}


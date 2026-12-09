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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExecuteDatabaseStatementResponse extends AbstractModel {

    /**
    * <p>平台托管 PostgreSQL 的库 ID。</p>
    */
    @SerializedName("DatabaseId")
    @Expose
    private String DatabaseId;

    /**
    * <p>实际执行范围，回显 ADMIN。</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>最后一条语句的 PostgreSQL 命令标签。</p>
    */
    @SerializedName("Command")
    @Expose
    private String Command;

    /**
    * <p>最后一条语句影响或返回的行数。</p>
    */
    @SerializedName("RowCount")
    @Expose
    private Long RowCount;

    /**
    * <p>最后一条语句的行结果，JSON 数组字符串。</p>
    */
    @SerializedName("Rows")
    @Expose
    private String Rows;

    /**
    * <p>最后一条语句的结果是否截断。</p>
    */
    @SerializedName("Truncated")
    @Expose
    private Boolean Truncated;

    /**
    * <p>逐条结果的 JSON 数组字符串；解码后的 Rows 是数组。</p>
    */
    @SerializedName("Results")
    @Expose
    private String Results;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>平台托管 PostgreSQL 的库 ID。</p> 
     * @return DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p>
     */
    public String getDatabaseId() {
        return this.DatabaseId;
    }

    /**
     * Set <p>平台托管 PostgreSQL 的库 ID。</p>
     * @param DatabaseId <p>平台托管 PostgreSQL 的库 ID。</p>
     */
    public void setDatabaseId(String DatabaseId) {
        this.DatabaseId = DatabaseId;
    }

    /**
     * Get <p>实际执行范围，回显 ADMIN。</p> 
     * @return Scope <p>实际执行范围，回显 ADMIN。</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>实际执行范围，回显 ADMIN。</p>
     * @param Scope <p>实际执行范围，回显 ADMIN。</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>最后一条语句的 PostgreSQL 命令标签。</p> 
     * @return Command <p>最后一条语句的 PostgreSQL 命令标签。</p>
     */
    public String getCommand() {
        return this.Command;
    }

    /**
     * Set <p>最后一条语句的 PostgreSQL 命令标签。</p>
     * @param Command <p>最后一条语句的 PostgreSQL 命令标签。</p>
     */
    public void setCommand(String Command) {
        this.Command = Command;
    }

    /**
     * Get <p>最后一条语句影响或返回的行数。</p> 
     * @return RowCount <p>最后一条语句影响或返回的行数。</p>
     */
    public Long getRowCount() {
        return this.RowCount;
    }

    /**
     * Set <p>最后一条语句影响或返回的行数。</p>
     * @param RowCount <p>最后一条语句影响或返回的行数。</p>
     */
    public void setRowCount(Long RowCount) {
        this.RowCount = RowCount;
    }

    /**
     * Get <p>最后一条语句的行结果，JSON 数组字符串。</p> 
     * @return Rows <p>最后一条语句的行结果，JSON 数组字符串。</p>
     */
    public String getRows() {
        return this.Rows;
    }

    /**
     * Set <p>最后一条语句的行结果，JSON 数组字符串。</p>
     * @param Rows <p>最后一条语句的行结果，JSON 数组字符串。</p>
     */
    public void setRows(String Rows) {
        this.Rows = Rows;
    }

    /**
     * Get <p>最后一条语句的结果是否截断。</p> 
     * @return Truncated <p>最后一条语句的结果是否截断。</p>
     */
    public Boolean getTruncated() {
        return this.Truncated;
    }

    /**
     * Set <p>最后一条语句的结果是否截断。</p>
     * @param Truncated <p>最后一条语句的结果是否截断。</p>
     */
    public void setTruncated(Boolean Truncated) {
        this.Truncated = Truncated;
    }

    /**
     * Get <p>逐条结果的 JSON 数组字符串；解码后的 Rows 是数组。</p> 
     * @return Results <p>逐条结果的 JSON 数组字符串；解码后的 Rows 是数组。</p>
     */
    public String getResults() {
        return this.Results;
    }

    /**
     * Set <p>逐条结果的 JSON 数组字符串；解码后的 Rows 是数组。</p>
     * @param Results <p>逐条结果的 JSON 数组字符串；解码后的 Rows 是数组。</p>
     */
    public void setResults(String Results) {
        this.Results = Results;
    }

    /**
     * Get 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。 
     * @return RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public String getRequestId() {
        return this.RequestId;
    }

    /**
     * Set 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     * @param RequestId 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
     */
    public void setRequestId(String RequestId) {
        this.RequestId = RequestId;
    }

    public ExecuteDatabaseStatementResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExecuteDatabaseStatementResponse(ExecuteDatabaseStatementResponse source) {
        if (source.DatabaseId != null) {
            this.DatabaseId = new String(source.DatabaseId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.Command != null) {
            this.Command = new String(source.Command);
        }
        if (source.RowCount != null) {
            this.RowCount = new Long(source.RowCount);
        }
        if (source.Rows != null) {
            this.Rows = new String(source.Rows);
        }
        if (source.Truncated != null) {
            this.Truncated = new Boolean(source.Truncated);
        }
        if (source.Results != null) {
            this.Results = new String(source.Results);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "DatabaseId", this.DatabaseId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "Command", this.Command);
        this.setParamSimple(map, prefix + "RowCount", this.RowCount);
        this.setParamSimple(map, prefix + "Rows", this.Rows);
        this.setParamSimple(map, prefix + "Truncated", this.Truncated);
        this.setParamSimple(map, prefix + "Results", this.Results);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


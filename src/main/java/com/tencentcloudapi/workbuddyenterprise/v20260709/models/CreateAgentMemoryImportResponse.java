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
package com.tencentcloudapi.workbuddyenterprise.v20260709.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class CreateAgentMemoryImportResponse extends AbstractModel {

    /**
    * <p>导入 ID</p>
    */
    @SerializedName("ImportId")
    @Expose
    private String ImportId;

    /**
    * <p>回显</p>
    */
    @SerializedName("Scope")
    @Expose
    private String Scope;

    /**
    * <p>受理状态：全部段已提交为 RUNNING；只提交了一部分为 PARTIAL_FAILED；一段都没提交上为 FAILED</p>
    */
    @SerializedName("Status")
    @Expose
    private String Status;

    /**
    * <p>切分后的总段数</p>
    */
    @SerializedName("SegmentCount")
    @Expose
    private Long SegmentCount;

    /**
    * <p>已提交给平台的段数</p>
    */
    @SerializedName("SubmittedCount")
    @Expose
    private Long SubmittedCount;

    /**
    * <p>创建时间（RFC3339，UTC）</p>
    */
    @SerializedName("CreatedTime")
    @Expose
    private String CreatedTime;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>导入 ID</p> 
     * @return ImportId <p>导入 ID</p>
     */
    public String getImportId() {
        return this.ImportId;
    }

    /**
     * Set <p>导入 ID</p>
     * @param ImportId <p>导入 ID</p>
     */
    public void setImportId(String ImportId) {
        this.ImportId = ImportId;
    }

    /**
     * Get <p>回显</p> 
     * @return Scope <p>回显</p>
     */
    public String getScope() {
        return this.Scope;
    }

    /**
     * Set <p>回显</p>
     * @param Scope <p>回显</p>
     */
    public void setScope(String Scope) {
        this.Scope = Scope;
    }

    /**
     * Get <p>受理状态：全部段已提交为 RUNNING；只提交了一部分为 PARTIAL_FAILED；一段都没提交上为 FAILED</p> 
     * @return Status <p>受理状态：全部段已提交为 RUNNING；只提交了一部分为 PARTIAL_FAILED；一段都没提交上为 FAILED</p>
     */
    public String getStatus() {
        return this.Status;
    }

    /**
     * Set <p>受理状态：全部段已提交为 RUNNING；只提交了一部分为 PARTIAL_FAILED；一段都没提交上为 FAILED</p>
     * @param Status <p>受理状态：全部段已提交为 RUNNING；只提交了一部分为 PARTIAL_FAILED；一段都没提交上为 FAILED</p>
     */
    public void setStatus(String Status) {
        this.Status = Status;
    }

    /**
     * Get <p>切分后的总段数</p> 
     * @return SegmentCount <p>切分后的总段数</p>
     */
    public Long getSegmentCount() {
        return this.SegmentCount;
    }

    /**
     * Set <p>切分后的总段数</p>
     * @param SegmentCount <p>切分后的总段数</p>
     */
    public void setSegmentCount(Long SegmentCount) {
        this.SegmentCount = SegmentCount;
    }

    /**
     * Get <p>已提交给平台的段数</p> 
     * @return SubmittedCount <p>已提交给平台的段数</p>
     */
    public Long getSubmittedCount() {
        return this.SubmittedCount;
    }

    /**
     * Set <p>已提交给平台的段数</p>
     * @param SubmittedCount <p>已提交给平台的段数</p>
     */
    public void setSubmittedCount(Long SubmittedCount) {
        this.SubmittedCount = SubmittedCount;
    }

    /**
     * Get <p>创建时间（RFC3339，UTC）</p> 
     * @return CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public String getCreatedTime() {
        return this.CreatedTime;
    }

    /**
     * Set <p>创建时间（RFC3339，UTC）</p>
     * @param CreatedTime <p>创建时间（RFC3339，UTC）</p>
     */
    public void setCreatedTime(String CreatedTime) {
        this.CreatedTime = CreatedTime;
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

    public CreateAgentMemoryImportResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateAgentMemoryImportResponse(CreateAgentMemoryImportResponse source) {
        if (source.ImportId != null) {
            this.ImportId = new String(source.ImportId);
        }
        if (source.Scope != null) {
            this.Scope = new String(source.Scope);
        }
        if (source.Status != null) {
            this.Status = new String(source.Status);
        }
        if (source.SegmentCount != null) {
            this.SegmentCount = new Long(source.SegmentCount);
        }
        if (source.SubmittedCount != null) {
            this.SubmittedCount = new Long(source.SubmittedCount);
        }
        if (source.CreatedTime != null) {
            this.CreatedTime = new String(source.CreatedTime);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ImportId", this.ImportId);
        this.setParamSimple(map, prefix + "Scope", this.Scope);
        this.setParamSimple(map, prefix + "Status", this.Status);
        this.setParamSimple(map, prefix + "SegmentCount", this.SegmentCount);
        this.setParamSimple(map, prefix + "SubmittedCount", this.SubmittedCount);
        this.setParamSimple(map, prefix + "CreatedTime", this.CreatedTime);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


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
package com.tencentcloudapi.oceanus.v20190422.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeJobSavepointRequest extends AbstractModel {

    /**
    * <p>作业 SerialId</p>
    */
    @SerializedName("JobId")
    @Expose
    private String JobId;

    /**
    * <p>分页参数，单页总数</p>
    */
    @SerializedName("Limit")
    @Expose
    private Long Limit;

    /**
    * <p>分页参数，偏移量</p>
    */
    @SerializedName("Offset")
    @Expose
    private Long Offset;

    /**
    * <p>工作空间 SerialId</p>
    */
    @SerializedName("WorkSpaceId")
    @Expose
    private String WorkSpaceId;

    /**
    * <p>2 是checkpoint<br>1 是触发savepoint<br>3 停止触发的savepoint</p>
    */
    @SerializedName("RecordTypes")
    @Expose
    private Long [] RecordTypes;

    /**
    * <p>实例id</p>
    */
    @SerializedName("JobInstanceSerialId")
    @Expose
    private String JobInstanceSerialId;

    /**
     * Get <p>作业 SerialId</p> 
     * @return JobId <p>作业 SerialId</p>
     */
    public String getJobId() {
        return this.JobId;
    }

    /**
     * Set <p>作业 SerialId</p>
     * @param JobId <p>作业 SerialId</p>
     */
    public void setJobId(String JobId) {
        this.JobId = JobId;
    }

    /**
     * Get <p>分页参数，单页总数</p> 
     * @return Limit <p>分页参数，单页总数</p>
     */
    public Long getLimit() {
        return this.Limit;
    }

    /**
     * Set <p>分页参数，单页总数</p>
     * @param Limit <p>分页参数，单页总数</p>
     */
    public void setLimit(Long Limit) {
        this.Limit = Limit;
    }

    /**
     * Get <p>分页参数，偏移量</p> 
     * @return Offset <p>分页参数，偏移量</p>
     */
    public Long getOffset() {
        return this.Offset;
    }

    /**
     * Set <p>分页参数，偏移量</p>
     * @param Offset <p>分页参数，偏移量</p>
     */
    public void setOffset(Long Offset) {
        this.Offset = Offset;
    }

    /**
     * Get <p>工作空间 SerialId</p> 
     * @return WorkSpaceId <p>工作空间 SerialId</p>
     */
    public String getWorkSpaceId() {
        return this.WorkSpaceId;
    }

    /**
     * Set <p>工作空间 SerialId</p>
     * @param WorkSpaceId <p>工作空间 SerialId</p>
     */
    public void setWorkSpaceId(String WorkSpaceId) {
        this.WorkSpaceId = WorkSpaceId;
    }

    /**
     * Get <p>2 是checkpoint<br>1 是触发savepoint<br>3 停止触发的savepoint</p> 
     * @return RecordTypes <p>2 是checkpoint<br>1 是触发savepoint<br>3 停止触发的savepoint</p>
     */
    public Long [] getRecordTypes() {
        return this.RecordTypes;
    }

    /**
     * Set <p>2 是checkpoint<br>1 是触发savepoint<br>3 停止触发的savepoint</p>
     * @param RecordTypes <p>2 是checkpoint<br>1 是触发savepoint<br>3 停止触发的savepoint</p>
     */
    public void setRecordTypes(Long [] RecordTypes) {
        this.RecordTypes = RecordTypes;
    }

    /**
     * Get <p>实例id</p> 
     * @return JobInstanceSerialId <p>实例id</p>
     */
    public String getJobInstanceSerialId() {
        return this.JobInstanceSerialId;
    }

    /**
     * Set <p>实例id</p>
     * @param JobInstanceSerialId <p>实例id</p>
     */
    public void setJobInstanceSerialId(String JobInstanceSerialId) {
        this.JobInstanceSerialId = JobInstanceSerialId;
    }

    public DescribeJobSavepointRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJobSavepointRequest(DescribeJobSavepointRequest source) {
        if (source.JobId != null) {
            this.JobId = new String(source.JobId);
        }
        if (source.Limit != null) {
            this.Limit = new Long(source.Limit);
        }
        if (source.Offset != null) {
            this.Offset = new Long(source.Offset);
        }
        if (source.WorkSpaceId != null) {
            this.WorkSpaceId = new String(source.WorkSpaceId);
        }
        if (source.RecordTypes != null) {
            this.RecordTypes = new Long[source.RecordTypes.length];
            for (int i = 0; i < source.RecordTypes.length; i++) {
                this.RecordTypes[i] = new Long(source.RecordTypes[i]);
            }
        }
        if (source.JobInstanceSerialId != null) {
            this.JobInstanceSerialId = new String(source.JobInstanceSerialId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "JobId", this.JobId);
        this.setParamSimple(map, prefix + "Limit", this.Limit);
        this.setParamSimple(map, prefix + "Offset", this.Offset);
        this.setParamSimple(map, prefix + "WorkSpaceId", this.WorkSpaceId);
        this.setParamArraySimple(map, prefix + "RecordTypes.", this.RecordTypes);
        this.setParamSimple(map, prefix + "JobInstanceSerialId", this.JobInstanceSerialId);

    }
}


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

public class DescribeJobDetailRequest extends AbstractModel {

    /**
    * <p>flink rest api 路径</p>
    */
    @SerializedName("Path")
    @Expose
    private String Path;

    /**
    * <p>作业id</p>
    */
    @SerializedName("JobSerialId")
    @Expose
    private String JobSerialId;

    /**
    * <p>请求rest api 方法</p>
    */
    @SerializedName("Method")
    @Expose
    private String Method;

    /**
    * <p>作业实例id</p>
    */
    @SerializedName("JobInstanceSerialId")
    @Expose
    private String JobInstanceSerialId;

    /**
     * Get <p>flink rest api 路径</p> 
     * @return Path <p>flink rest api 路径</p>
     */
    public String getPath() {
        return this.Path;
    }

    /**
     * Set <p>flink rest api 路径</p>
     * @param Path <p>flink rest api 路径</p>
     */
    public void setPath(String Path) {
        this.Path = Path;
    }

    /**
     * Get <p>作业id</p> 
     * @return JobSerialId <p>作业id</p>
     */
    public String getJobSerialId() {
        return this.JobSerialId;
    }

    /**
     * Set <p>作业id</p>
     * @param JobSerialId <p>作业id</p>
     */
    public void setJobSerialId(String JobSerialId) {
        this.JobSerialId = JobSerialId;
    }

    /**
     * Get <p>请求rest api 方法</p> 
     * @return Method <p>请求rest api 方法</p>
     */
    public String getMethod() {
        return this.Method;
    }

    /**
     * Set <p>请求rest api 方法</p>
     * @param Method <p>请求rest api 方法</p>
     */
    public void setMethod(String Method) {
        this.Method = Method;
    }

    /**
     * Get <p>作业实例id</p> 
     * @return JobInstanceSerialId <p>作业实例id</p>
     */
    public String getJobInstanceSerialId() {
        return this.JobInstanceSerialId;
    }

    /**
     * Set <p>作业实例id</p>
     * @param JobInstanceSerialId <p>作业实例id</p>
     */
    public void setJobInstanceSerialId(String JobInstanceSerialId) {
        this.JobInstanceSerialId = JobInstanceSerialId;
    }

    public DescribeJobDetailRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeJobDetailRequest(DescribeJobDetailRequest source) {
        if (source.Path != null) {
            this.Path = new String(source.Path);
        }
        if (source.JobSerialId != null) {
            this.JobSerialId = new String(source.JobSerialId);
        }
        if (source.Method != null) {
            this.Method = new String(source.Method);
        }
        if (source.JobInstanceSerialId != null) {
            this.JobInstanceSerialId = new String(source.JobInstanceSerialId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Path", this.Path);
        this.setParamSimple(map, prefix + "JobSerialId", this.JobSerialId);
        this.setParamSimple(map, prefix + "Method", this.Method);
        this.setParamSimple(map, prefix + "JobInstanceSerialId", this.JobInstanceSerialId);

    }
}


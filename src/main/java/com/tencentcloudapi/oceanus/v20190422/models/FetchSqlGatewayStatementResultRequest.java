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

public class FetchSqlGatewayStatementResultRequest extends AbstractModel {

    /**
    * <p>集群ID</p>
    */
    @SerializedName("ClusterId")
    @Expose
    private String ClusterId;

    /**
    * <p>Sql Gateway会话ID</p>
    */
    @SerializedName("SessionId")
    @Expose
    private String SessionId;

    /**
    * <p>sql的查询id</p>
    */
    @SerializedName("OperationHandleId")
    @Expose
    private String OperationHandleId;

    /**
    * <p>下一条结果的获取url，首次获取执行结果时可以为空，当获取下一批查询结果时需要传递</p>
    */
    @SerializedName("ResultUri")
    @Expose
    private String ResultUri;

    /**
    * <p>flink version</p>
    */
    @SerializedName("FlinkVersion")
    @Expose
    private String FlinkVersion;

    /**
     * Get <p>集群ID</p> 
     * @return ClusterId <p>集群ID</p>
     */
    public String getClusterId() {
        return this.ClusterId;
    }

    /**
     * Set <p>集群ID</p>
     * @param ClusterId <p>集群ID</p>
     */
    public void setClusterId(String ClusterId) {
        this.ClusterId = ClusterId;
    }

    /**
     * Get <p>Sql Gateway会话ID</p> 
     * @return SessionId <p>Sql Gateway会话ID</p>
     */
    public String getSessionId() {
        return this.SessionId;
    }

    /**
     * Set <p>Sql Gateway会话ID</p>
     * @param SessionId <p>Sql Gateway会话ID</p>
     */
    public void setSessionId(String SessionId) {
        this.SessionId = SessionId;
    }

    /**
     * Get <p>sql的查询id</p> 
     * @return OperationHandleId <p>sql的查询id</p>
     */
    public String getOperationHandleId() {
        return this.OperationHandleId;
    }

    /**
     * Set <p>sql的查询id</p>
     * @param OperationHandleId <p>sql的查询id</p>
     */
    public void setOperationHandleId(String OperationHandleId) {
        this.OperationHandleId = OperationHandleId;
    }

    /**
     * Get <p>下一条结果的获取url，首次获取执行结果时可以为空，当获取下一批查询结果时需要传递</p> 
     * @return ResultUri <p>下一条结果的获取url，首次获取执行结果时可以为空，当获取下一批查询结果时需要传递</p>
     */
    public String getResultUri() {
        return this.ResultUri;
    }

    /**
     * Set <p>下一条结果的获取url，首次获取执行结果时可以为空，当获取下一批查询结果时需要传递</p>
     * @param ResultUri <p>下一条结果的获取url，首次获取执行结果时可以为空，当获取下一批查询结果时需要传递</p>
     */
    public void setResultUri(String ResultUri) {
        this.ResultUri = ResultUri;
    }

    /**
     * Get <p>flink version</p> 
     * @return FlinkVersion <p>flink version</p>
     */
    public String getFlinkVersion() {
        return this.FlinkVersion;
    }

    /**
     * Set <p>flink version</p>
     * @param FlinkVersion <p>flink version</p>
     */
    public void setFlinkVersion(String FlinkVersion) {
        this.FlinkVersion = FlinkVersion;
    }

    public FetchSqlGatewayStatementResultRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public FetchSqlGatewayStatementResultRequest(FetchSqlGatewayStatementResultRequest source) {
        if (source.ClusterId != null) {
            this.ClusterId = new String(source.ClusterId);
        }
        if (source.SessionId != null) {
            this.SessionId = new String(source.SessionId);
        }
        if (source.OperationHandleId != null) {
            this.OperationHandleId = new String(source.OperationHandleId);
        }
        if (source.ResultUri != null) {
            this.ResultUri = new String(source.ResultUri);
        }
        if (source.FlinkVersion != null) {
            this.FlinkVersion = new String(source.FlinkVersion);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ClusterId", this.ClusterId);
        this.setParamSimple(map, prefix + "SessionId", this.SessionId);
        this.setParamSimple(map, prefix + "OperationHandleId", this.OperationHandleId);
        this.setParamSimple(map, prefix + "ResultUri", this.ResultUri);
        this.setParamSimple(map, prefix + "FlinkVersion", this.FlinkVersion);

    }
}


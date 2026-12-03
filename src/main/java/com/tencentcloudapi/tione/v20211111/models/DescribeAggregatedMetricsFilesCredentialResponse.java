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

public class DescribeAggregatedMetricsFilesCredentialResponse extends AbstractModel {

    /**
    * 临时COS目录
    */
    @SerializedName("TempFolder")
    @Expose
    private String TempFolder;

    /**
    * 临时COS桶
    */
    @SerializedName("TempBucket")
    @Expose
    private String TempBucket;

    /**
    * 临时COS凭证
    */
    @SerializedName("TempCosCredential")
    @Expose
    private EvaluationCOSCredential TempCosCredential;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 临时COS目录 
     * @return TempFolder 临时COS目录
     */
    public String getTempFolder() {
        return this.TempFolder;
    }

    /**
     * Set 临时COS目录
     * @param TempFolder 临时COS目录
     */
    public void setTempFolder(String TempFolder) {
        this.TempFolder = TempFolder;
    }

    /**
     * Get 临时COS桶 
     * @return TempBucket 临时COS桶
     */
    public String getTempBucket() {
        return this.TempBucket;
    }

    /**
     * Set 临时COS桶
     * @param TempBucket 临时COS桶
     */
    public void setTempBucket(String TempBucket) {
        this.TempBucket = TempBucket;
    }

    /**
     * Get 临时COS凭证 
     * @return TempCosCredential 临时COS凭证
     */
    public EvaluationCOSCredential getTempCosCredential() {
        return this.TempCosCredential;
    }

    /**
     * Set 临时COS凭证
     * @param TempCosCredential 临时COS凭证
     */
    public void setTempCosCredential(EvaluationCOSCredential TempCosCredential) {
        this.TempCosCredential = TempCosCredential;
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

    public DescribeAggregatedMetricsFilesCredentialResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeAggregatedMetricsFilesCredentialResponse(DescribeAggregatedMetricsFilesCredentialResponse source) {
        if (source.TempFolder != null) {
            this.TempFolder = new String(source.TempFolder);
        }
        if (source.TempBucket != null) {
            this.TempBucket = new String(source.TempBucket);
        }
        if (source.TempCosCredential != null) {
            this.TempCosCredential = new EvaluationCOSCredential(source.TempCosCredential);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TempFolder", this.TempFolder);
        this.setParamSimple(map, prefix + "TempBucket", this.TempBucket);
        this.setParamObj(map, prefix + "TempCosCredential.", this.TempCosCredential);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


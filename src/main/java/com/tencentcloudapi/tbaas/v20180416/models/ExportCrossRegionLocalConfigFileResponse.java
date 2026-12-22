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
package com.tencentcloudapi.tbaas.v20180416.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ExportCrossRegionLocalConfigFileResponse extends AbstractModel {

    /**
    * <p>互联配置文件名称</p>
    */
    @SerializedName("CrossRegionConfigFileName")
    @Expose
    private String CrossRegionConfigFileName;

    /**
    * <p>互联配置文件内容</p>
    */
    @SerializedName("CrossRegionConfigFile")
    @Expose
    private String CrossRegionConfigFile;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>互联配置文件名称</p> 
     * @return CrossRegionConfigFileName <p>互联配置文件名称</p>
     */
    public String getCrossRegionConfigFileName() {
        return this.CrossRegionConfigFileName;
    }

    /**
     * Set <p>互联配置文件名称</p>
     * @param CrossRegionConfigFileName <p>互联配置文件名称</p>
     */
    public void setCrossRegionConfigFileName(String CrossRegionConfigFileName) {
        this.CrossRegionConfigFileName = CrossRegionConfigFileName;
    }

    /**
     * Get <p>互联配置文件内容</p> 
     * @return CrossRegionConfigFile <p>互联配置文件内容</p>
     */
    public String getCrossRegionConfigFile() {
        return this.CrossRegionConfigFile;
    }

    /**
     * Set <p>互联配置文件内容</p>
     * @param CrossRegionConfigFile <p>互联配置文件内容</p>
     */
    public void setCrossRegionConfigFile(String CrossRegionConfigFile) {
        this.CrossRegionConfigFile = CrossRegionConfigFile;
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

    public ExportCrossRegionLocalConfigFileResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportCrossRegionLocalConfigFileResponse(ExportCrossRegionLocalConfigFileResponse source) {
        if (source.CrossRegionConfigFileName != null) {
            this.CrossRegionConfigFileName = new String(source.CrossRegionConfigFileName);
        }
        if (source.CrossRegionConfigFile != null) {
            this.CrossRegionConfigFile = new String(source.CrossRegionConfigFile);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CrossRegionConfigFileName", this.CrossRegionConfigFileName);
        this.setParamSimple(map, prefix + "CrossRegionConfigFile", this.CrossRegionConfigFile);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


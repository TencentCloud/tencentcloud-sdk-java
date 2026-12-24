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
package com.tencentcloudapi.csip.v20221121.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeUserSecurityLakeInfoListResponse extends AbstractModel {

    /**
    * 账号安全湖列表
    */
    @SerializedName("List")
    @Expose
    private UserSecurityLakeInfo [] List;

    /**
    * 已勾选账号日志接入量
    */
    @SerializedName("SelectedLogIngestion")
    @Expose
    private Long SelectedLogIngestion;

    /**
    * 已勾选账号日志存储量
    */
    @SerializedName("SelectedLogStorage")
    @Expose
    private Long SelectedLogStorage;

    /**
    * 安全湖数量
    */
    @SerializedName("Count")
    @Expose
    private Long Count;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get 账号安全湖列表 
     * @return List 账号安全湖列表
     */
    public UserSecurityLakeInfo [] getList() {
        return this.List;
    }

    /**
     * Set 账号安全湖列表
     * @param List 账号安全湖列表
     */
    public void setList(UserSecurityLakeInfo [] List) {
        this.List = List;
    }

    /**
     * Get 已勾选账号日志接入量 
     * @return SelectedLogIngestion 已勾选账号日志接入量
     */
    public Long getSelectedLogIngestion() {
        return this.SelectedLogIngestion;
    }

    /**
     * Set 已勾选账号日志接入量
     * @param SelectedLogIngestion 已勾选账号日志接入量
     */
    public void setSelectedLogIngestion(Long SelectedLogIngestion) {
        this.SelectedLogIngestion = SelectedLogIngestion;
    }

    /**
     * Get 已勾选账号日志存储量 
     * @return SelectedLogStorage 已勾选账号日志存储量
     */
    public Long getSelectedLogStorage() {
        return this.SelectedLogStorage;
    }

    /**
     * Set 已勾选账号日志存储量
     * @param SelectedLogStorage 已勾选账号日志存储量
     */
    public void setSelectedLogStorage(Long SelectedLogStorage) {
        this.SelectedLogStorage = SelectedLogStorage;
    }

    /**
     * Get 安全湖数量 
     * @return Count 安全湖数量
     */
    public Long getCount() {
        return this.Count;
    }

    /**
     * Set 安全湖数量
     * @param Count 安全湖数量
     */
    public void setCount(Long Count) {
        this.Count = Count;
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

    public DescribeUserSecurityLakeInfoListResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeUserSecurityLakeInfoListResponse(DescribeUserSecurityLakeInfoListResponse source) {
        if (source.List != null) {
            this.List = new UserSecurityLakeInfo[source.List.length];
            for (int i = 0; i < source.List.length; i++) {
                this.List[i] = new UserSecurityLakeInfo(source.List[i]);
            }
        }
        if (source.SelectedLogIngestion != null) {
            this.SelectedLogIngestion = new Long(source.SelectedLogIngestion);
        }
        if (source.SelectedLogStorage != null) {
            this.SelectedLogStorage = new Long(source.SelectedLogStorage);
        }
        if (source.Count != null) {
            this.Count = new Long(source.Count);
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "List.", this.List);
        this.setParamSimple(map, prefix + "SelectedLogIngestion", this.SelectedLogIngestion);
        this.setParamSimple(map, prefix + "SelectedLogStorage", this.SelectedLogStorage);
        this.setParamSimple(map, prefix + "Count", this.Count);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


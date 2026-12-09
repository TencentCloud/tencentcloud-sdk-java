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
package com.tencentcloudapi.cloudapp.v20220530.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DescribeCloudappLicenseResponse extends AbstractModel {

    /**
    * <p>主商品 License 信息</p>
    */
    @SerializedName("MainLicense")
    @Expose
    private License MainLicense;

    /**
    * <p>增购项 License 信息</p>
    */
    @SerializedName("AdditionLicenseList")
    @Expose
    private License [] AdditionLicenseList;

    /**
    * <p>按量计费项信息</p>
    */
    @SerializedName("DosageItems")
    @Expose
    private DosageInfo [] DosageItems;

    /**
    * <p>资源包信息</p>
    */
    @SerializedName("ResourcePacks")
    @Expose
    private ResourcePackLicense [] ResourcePacks;

    /**
    * 唯一请求 ID，由服务端生成，每次请求都会返回（若请求因其他原因未能抵达服务端，则该次请求不会获得 RequestId）。定位问题时需要提供该次请求的 RequestId。
    */
    @SerializedName("RequestId")
    @Expose
    private String RequestId;

    /**
     * Get <p>主商品 License 信息</p> 
     * @return MainLicense <p>主商品 License 信息</p>
     */
    public License getMainLicense() {
        return this.MainLicense;
    }

    /**
     * Set <p>主商品 License 信息</p>
     * @param MainLicense <p>主商品 License 信息</p>
     */
    public void setMainLicense(License MainLicense) {
        this.MainLicense = MainLicense;
    }

    /**
     * Get <p>增购项 License 信息</p> 
     * @return AdditionLicenseList <p>增购项 License 信息</p>
     */
    public License [] getAdditionLicenseList() {
        return this.AdditionLicenseList;
    }

    /**
     * Set <p>增购项 License 信息</p>
     * @param AdditionLicenseList <p>增购项 License 信息</p>
     */
    public void setAdditionLicenseList(License [] AdditionLicenseList) {
        this.AdditionLicenseList = AdditionLicenseList;
    }

    /**
     * Get <p>按量计费项信息</p> 
     * @return DosageItems <p>按量计费项信息</p>
     */
    public DosageInfo [] getDosageItems() {
        return this.DosageItems;
    }

    /**
     * Set <p>按量计费项信息</p>
     * @param DosageItems <p>按量计费项信息</p>
     */
    public void setDosageItems(DosageInfo [] DosageItems) {
        this.DosageItems = DosageItems;
    }

    /**
     * Get <p>资源包信息</p> 
     * @return ResourcePacks <p>资源包信息</p>
     */
    public ResourcePackLicense [] getResourcePacks() {
        return this.ResourcePacks;
    }

    /**
     * Set <p>资源包信息</p>
     * @param ResourcePacks <p>资源包信息</p>
     */
    public void setResourcePacks(ResourcePackLicense [] ResourcePacks) {
        this.ResourcePacks = ResourcePacks;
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

    public DescribeCloudappLicenseResponse() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DescribeCloudappLicenseResponse(DescribeCloudappLicenseResponse source) {
        if (source.MainLicense != null) {
            this.MainLicense = new License(source.MainLicense);
        }
        if (source.AdditionLicenseList != null) {
            this.AdditionLicenseList = new License[source.AdditionLicenseList.length];
            for (int i = 0; i < source.AdditionLicenseList.length; i++) {
                this.AdditionLicenseList[i] = new License(source.AdditionLicenseList[i]);
            }
        }
        if (source.DosageItems != null) {
            this.DosageItems = new DosageInfo[source.DosageItems.length];
            for (int i = 0; i < source.DosageItems.length; i++) {
                this.DosageItems[i] = new DosageInfo(source.DosageItems[i]);
            }
        }
        if (source.ResourcePacks != null) {
            this.ResourcePacks = new ResourcePackLicense[source.ResourcePacks.length];
            for (int i = 0; i < source.ResourcePacks.length; i++) {
                this.ResourcePacks[i] = new ResourcePackLicense(source.ResourcePacks[i]);
            }
        }
        if (source.RequestId != null) {
            this.RequestId = new String(source.RequestId);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamObj(map, prefix + "MainLicense.", this.MainLicense);
        this.setParamArrayObj(map, prefix + "AdditionLicenseList.", this.AdditionLicenseList);
        this.setParamArrayObj(map, prefix + "DosageItems.", this.DosageItems);
        this.setParamArrayObj(map, prefix + "ResourcePacks.", this.ResourcePacks);
        this.setParamSimple(map, prefix + "RequestId", this.RequestId);

    }
}


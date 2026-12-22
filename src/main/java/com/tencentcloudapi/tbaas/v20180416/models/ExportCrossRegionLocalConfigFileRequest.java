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

public class ExportCrossRegionLocalConfigFileRequest extends AbstractModel {

    /**
    * <p>用户AppId列表</p>
    */
    @SerializedName("AppIdList")
    @Expose
    private String [] AppIdList;

    /**
     * Get <p>用户AppId列表</p> 
     * @return AppIdList <p>用户AppId列表</p>
     */
    public String [] getAppIdList() {
        return this.AppIdList;
    }

    /**
     * Set <p>用户AppId列表</p>
     * @param AppIdList <p>用户AppId列表</p>
     */
    public void setAppIdList(String [] AppIdList) {
        this.AppIdList = AppIdList;
    }

    public ExportCrossRegionLocalConfigFileRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ExportCrossRegionLocalConfigFileRequest(ExportCrossRegionLocalConfigFileRequest source) {
        if (source.AppIdList != null) {
            this.AppIdList = new String[source.AppIdList.length];
            for (int i = 0; i < source.AppIdList.length; i++) {
                this.AppIdList[i] = new String(source.AppIdList[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArraySimple(map, prefix + "AppIdList.", this.AppIdList);

    }
}


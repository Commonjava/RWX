/*
 * Copyright © 2010 Red Hat, Inc. (http://github.com/Commonjava/commonjava)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.commonjava.rwx.vocab;

import org.commonjava.rwx.error.CoercionException;
import org.commonjava.rwx.error.XmlRpcException;
import org.commonjava.rwx.util.ParseUtils;
import org.commonjava.rwx.util.RenderUtils;
import org.junit.Test;

import java.util.Collections;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;

public class ValueTypeNullTest
{
    @Test
    public void testNull() throws CoercionException, XmlRpcException
    {
        for ( final ValueType type : ValueType.values() )
        {
            if ( type == ValueType.NIL )
            {
                assertSame( Nil.NIL_VALUE, type.coercion().fromString( null ) );
            }
            else
            {
                assertNull( type.coercion().fromString( null ) );
            }

            assertNull( type.coercion().toString( null ) );
            assertNull( type.coercion().upgradeCast( null ) );
        }

        assertNull( ParseUtils.upgradeCast( Long.class, null ) );
        assertNull( ValueType.NIL.coercion().toString( Nil.NIL_VALUE ) );
        assertEquals( RenderUtils.toXMLString( Collections.singletonList( null ) ), RenderUtils.toXMLString( Collections.singletonList( Nil.NIL_VALUE ) ) );
    }
}
